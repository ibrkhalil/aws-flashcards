(ns aws-flashcards.core
  (:require [reagent.core :as r]
            [reagent.dom :as rdom]
            [bidi.bidi :as bidi]
            [pushy.core :as pushy]
            [aws-flashcards.routes :as routes]
            [aws-flashcards.navigation :as navigation]
            [aws-flashcards.iam :as iam]
            [aws-flashcards.s3 :as s3]
            [aws-flashcards.ec2 :as ec2]
            [aws-flashcards.lambda :as lambda]
            [aws-flashcards.dynamodb :as dynamodb]
            [aws-flashcards.vpc :as vpc]
            [aws-flashcards.cloudwatch :as cloudwatch]
            [aws-flashcards.api-gateway :as api-gateway]
            [aws-flashcards.code-services :as code-services]
            [aws-flashcards.kinesis :as kinesis]
            [aws-flashcards.kms :as kms]
            [aws-flashcards.cognito :as cognito]
            [aws-flashcards.sqs-sns :as sqs-sns]
            [aws-flashcards.rds :as rds]
            [aws-flashcards.route53 :as route53]
            [aws-flashcards.cloudfront :as cloudfront]
            [aws-flashcards.ecs :as ecs]
            [aws-flashcards.storage :as storage]))

(defonce current-page (r/atom :home))

(defn set-page! [page]
  (reset! current-page page))

(defn page []
  (case @current-page
    :home [navigation/navigation]
    :iam [iam/flashcards]
    :s3 [s3/flashcards]
    :ec2 [ec2/flashcards]
    :lambda [lambda/flashcards]
    :dynamodb [dynamodb/flashcards]
    :vpc [vpc/flashcards]
    :cloudwatch [cloudwatch/flashcards]
    :api-gateway [api-gateway/flashcards]
    :code-services [code-services/flashcards]
    :kinesis [kinesis/flashcards]
    :kms [kms/flashcards]
    :cognito [cognito/flashcards]
    :sqs-sns [sqs-sns/flashcards]
    :rds [rds/flashcards]
    :route53 [route53/flashcards]
    :cloudfront [cloudfront/flashcards]
    :ecs [ecs/flashcards]
    :storage [storage/flashcards]
    [navigation/navigation]))

(defn app []
  [page])

(defn mount-root []
  (rdom/render [app] (.getElementById js/document "app")))

(defn init []
  (routes/init-routes! set-page!)
  (mount-root))

(defn ^:dev/after-load reload []
  (mount-root))
