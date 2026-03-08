(ns aws-flashcards.routes
  (:require [bidi.bidi :as bidi]
            [pushy.core :as pushy]))

(def routes
  ["/" {""              :home
        "iam"           :iam
        "s3"            :s3
        "ec2"           :ec2
        "lambda"        :lambda
        "dynamodb"      :dynamodb
        "vpc"           :vpc
        "cloudwatch"    :cloudwatch
        "api-gateway"   :api-gateway
        "code-services" :code-services
        "kinesis"       :kinesis
        "kms"           :kms
        "cognito"       :cognito
        "sqs-sns"       :sqs-sns
        "rds"           :rds
        "route53"       :route53
        "cloudfront"    :cloudfront
        "ecs"           :ecs
        "storage"       :storage}])

(defn parse-url [url]
  (bidi/match-route routes url))

(defn dispatch-route [match set-page!]
  (when-let [page (:handler match)]
    (set-page! page)))

(defn init-routes! [set-page!]
  (pushy/start! (pushy/pushy #(dispatch-route % set-page!) parse-url)))

(defn url-for [page]
  (bidi/path-for routes page))
