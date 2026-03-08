(ns aws-flashcards.navigation
  (:require
   [aws-flashcards.routes :as routes]
   [reagent.core :as r]))

(def topics
  [{:name "IAM" :path (routes/url-for :iam) :description "Identity & Access Management" :icon "🔐"}
   {:name "Lambda" :path (routes/url-for :lambda) :description "Serverless Computing" :icon "λ"}
   {:name "API Gateway" :path (routes/url-for :api-gateway) :description "API Management" :icon "🚪"}
   {:name "DynamoDB" :path (routes/url-for :dynamodb) :description "NoSQL Database" :icon "🗄️"}
   {:name "S3" :path (routes/url-for :s3) :description "Simple Storage Service" :icon "🪣"}
   {:name "EC2" :path (routes/url-for :ec2) :description "Elastic Compute Cloud" :icon "💻"}
   {:name "VPC" :path (routes/url-for :vpc) :description "Virtual Private Cloud" :icon "🌐"}
   {:name "CloudWatch" :path (routes/url-for :cloudwatch) :description "Monitoring & Logs" :icon "📊"}
   {:name "Code Services" :path (routes/url-for :code-services) :description "CI/CD Pipeline" :icon "🔧"}
   {:name "Kinesis" :path (routes/url-for :kinesis) :description "Real-time Streaming" :icon "📡"}
   {:name "KMS" :path (routes/url-for :kms) :description "Key Management" :icon "🔑"}
   {:name "Cognito" :path (routes/url-for :cognito) :description "User Authentication" :icon "👤"}
   {:name "SQS/SNS" :path (routes/url-for :sqs-sns) :description "Messaging Services" :icon "📨"}
   {:name "RDS & Aurora" :path (routes/url-for :rds) :description "Relational Database" :icon "🗃️"}
   {:name "Route 53" :path (routes/url-for :route53) :description "DNS & Routing" :icon "🌍"}
   {:name "CloudFront" :path (routes/url-for :cloudfront) :description "Content Delivery" :icon "⚡"}
   {:name "ECS" :path (routes/url-for :ecs) :description "Container Orchestration" :icon "🐳"}
   {:name "Storage" :path (routes/url-for :storage) :description "EBS, EFS, FSx" :icon "💾"}])

(defn topic-card [_]
  (let [hover (r/atom false)]
    (fn [topic]
      [:a {:href (:path topic)
           :style (merge {:text-decoration "none"
                          :background "#13151f"
                          :border "1px solid #2a2d3e"
                          :border-radius "12px"
                          :padding "28px 24px"
                          :transition "all 0.3s ease"
                          :cursor "pointer"
                          :display "flex"
                          :flex-direction "column"
                          :gap "8px"}
                         (when @hover
                           {:transform "translateY(-4px)"
                            :border "1px solid #f0a500"
                            :box-shadow "0 8px 24px rgba(240, 165, 0, 0.2)"}))
           :on-mouse-enter #(reset! hover true)
           :on-mouse-leave #(reset! hover false)}
       [:div {:style {:font-size "2rem" :margin-bottom "8px"}} (:icon topic)]
       [:div {:style {:color "#f0a500" :font-size "1.2rem" :font-weight "600" :letter-spacing "0.05em"}}
        (:name topic)]
       [:div {:style {:color "#888" :font-size "0.85rem"}}
        (:description topic)]])))

(defn navigation []
  [:div {:style {:min-height "100vh"
                 :background "#0f1117"
                 :display "flex"
                 :flex-direction "column"
                 :align-items "center"
                 :justify-content "center"
                 :font-family "'Georgia', serif"
                 :padding "40px 20px"}}
   [:div {:style {:max-width "800px" :width "100%"}}
    [:h1 {:style {:color "#f0a500"
                  :font-size "2rem"
                  :letter-spacing "0.2em"
                  :text-transform "uppercase"
                  :text-align "center"
                  :margin-bottom "12px"}}
     "AWS Flashcards"]
    [:p {:style {:color "#888"
                 :font-size "1rem"
                 :text-align "center"
                 :margin-bottom "48px"}}
     "Developer Associate Exam Prep"]

    [:div {:style {:display "grid"
                   :grid-template-columns "repeat(auto-fit, minmax(240px, 1fr))"
                   :gap "20px"}}
     (for [topic topics]
       ^{:key (:name topic)}
       [topic-card topic])]

    [:div {:style {:margin-top "48px"
                   :text-align "center"
                   :color "#555"
                   :font-size "0.85rem"}}
     [:p "Study at your own pace • Track your progress • Review until confident"]]]])
