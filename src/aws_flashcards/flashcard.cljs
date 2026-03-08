(ns aws-flashcards.flashcard
  (:require [reagent.core :as r]))

(defn flashcard-component [_ _]
  (let [index (r/atom 0)
        flipped (r/atom false)
        known (r/atom #{})
        unknown (r/atom #{})]
    (fn [title cards-data]
      (let [card (nth cards-data @index)
            total (count cards-data)
            progress (int (* (/ (+ (count @known) (count @unknown)) total) 100))

            next-card (fn [result]
                        (if (= result :know)
                          (swap! known conj @index)
                          (swap! unknown conj @index))
                        (reset! flipped false)
                        (js/setTimeout #(swap! index (fn [i] (mod (inc i) total))) 150))

            reset-cards (fn []
                          (reset! index 0)
                          (reset! flipped false)
                          (reset! known #{})
                          (reset! unknown #{}))]

        [:div {:style {:min-height "100vh"
                       :background "#0f1117"
                       :display "flex"
                       :flex-direction "column"
                       :align-items "center"
                       :justify-content "center"
                       :font-family "'Georgia', serif"
                       :padding "20px"}}
         [:h1 {:style {:color "#f0a500"
                       :font-size "1.1rem"
                       :letter-spacing "0.2em"
                       :text-transform "uppercase"
                       :margin-bottom "8px"}}
          title]
         [:p {:style {:color "#555" :font-size "0.8rem" :margin-bottom "32px"}}
          (str "Card " (inc @index) " of " total)]

         ;; Progress bar
         [:div {:style {:width "340px"
                        :height "4px"
                        :background "#1e2130"
                        :border-radius "2px"
                        :margin-bottom "32px"}}
          [:div {:style {:height "100%"
                         :width (str progress "%")
                         :background "linear-gradient(90deg, #f0a500, #e05c00)"
                         :border-radius "2px"
                         :transition "width 0.4s ease"}}]]

         ;; Card
         [:div {:on-click #(swap! flipped not)
                :style {:width "340px"
                        :min-height "220px"
                        :border-radius "16px"
                        :cursor "pointer"
                        :background (if @flipped "#1a2a1a" "#13151f")
                        :border (if @flipped "1px solid #2a5a2a" "1px solid #2a2d3e")
                        :display "flex"
                        :flex-direction "column"
                        :align-items "center"
                        :justify-content "center"
                        :padding "32px 28px"
                        :text-align "center"
                        :transition "all 0.3s ease"
                        :box-shadow "0 8px 40px rgba(0,0,0,0.4)"}}
          [:div {:style {:font-size "0.65rem"
                         :letter-spacing "0.15em"
                         :color (if @flipped "#4a9a4a" "#f0a500")
                         :text-transform "uppercase"
                         :margin-bottom "16px"}}
           (if @flipped "Answer" "Question")]
          [:div {:style {:color "#e8e8e8"
                         :font-size "1rem"
                         :line-height "1.7"
                         :white-space "pre-line"}}
           (if @flipped (:a card) (:q card))]
          (when-not @flipped
            [:div {:style {:margin-top "24px" :color "#333" :font-size "0.75rem"}}
             "tap to reveal"])]

         ;; Action buttons
         (when @flipped
           [:div {:style {:display "flex" :gap "12px" :margin-top "24px"}}
            [:button {:on-click #(next-card :dontknow)
                      :style {:padding "10px 24px"
                              :border-radius "8px"
                              :border "1px solid #5a2a2a"
                              :background "#1a0f0f"
                              :color "#e05c5c"
                              :cursor "pointer"
                              :font-size "0.85rem"
                              :letter-spacing "0.05em"}}
             "✗ Still learning"]
            [:button {:on-click #(next-card :know)
                      :style {:padding "10px 24px"
                              :border-radius "8px"
                              :border "1px solid #2a5a2a"
                              :background "#0f1a0f"
                              :color "#5ae05c"
                              :cursor "pointer"
                              :font-size "0.85rem"
                              :letter-spacing "0.05em"}}
             "✓ Got it"]])

         ;; Stats
         [:div {:style {:margin-top "32px" :display "flex" :gap "24px"}}
          [:span {:style {:color "#5ae05c" :font-size "0.8rem"}}
           (str "✓ " (count @known) " known")]
          [:span {:style {:color "#e05c5c" :font-size "0.8rem"}}
           (str "✗ " (count @unknown) " learning")]]

         [:button {:on-click reset-cards
                   :style {:margin-top "16px"
                           :background "none"
                           :border "none"
                           :color "#333"
                           :cursor "pointer"
                           :font-size "0.75rem"
                           :text-decoration "underline"}}
          "restart"]

         ;; Back to home
         [:a {:href "/"
              :style {:margin-top "24px"
                      :color "#f0a500"
                      :font-size "0.85rem"
                      :text-decoration "none"
                      :border "1px solid #f0a500"
                      :padding "8px 16px"
                      :border-radius "6px"
                      :transition "all 0.2s ease"}
              :on-mouse-enter #(-> % .-target .-style (aset "background" "#f0a500"))
              :on-mouse-leave #(-> % .-target .-style (aset "background" "transparent"))}
          "← Back to Topics"]]))))
