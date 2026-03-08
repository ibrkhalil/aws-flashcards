(ns aws-flashcards.api-gateway
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon API Gateway?"
    :a "A fully managed service for creating, deploying, and managing REST, HTTP, and WebSocket APIs at any scale."}
   {:q "What are the API Gateway Types?"
    :a "REST API (full features), HTTP API (lower latency/cost), WebSocket API (bidirectional communication)."}
   {:q "What is an API Gateway Stage?"
    :a "A named reference to a deployment. Examples: dev, test, prod. Each stage has its own settings and endpoint."}
   {:q "What is API Gateway Deployment?"
    :a "A snapshot of your API configuration. Must create deployment to make changes live. Deployments are associated with stages."}
   {:q "What are API Gateway Integration Types?"
    :a "Lambda, HTTP/HTTP_PROXY, AWS Service (SNS, SQS, DynamoDB), Mock, VPC Link (private resources)."}
   {:q "What is API Gateway Lambda Proxy Integration?"
    :a "Passes entire request to Lambda as event. Lambda must return response in specific format. Simplifies integration."}
   {:q "What are API Gateway Request/Response Transformations?"
    :a "Use mapping templates (VTL) to modify requests before backend and responses before client. Convert formats."}
   {:q "What is API Gateway Caching?"
    :a "Cache endpoint responses to reduce backend calls. Configurable per stage, TTL 0-3600 seconds. Reduces latency and cost."}
   {:q "What is API Gateway Throttling?"
    :a "Limits: 10,000 requests/second and 5,000 concurrent requests per account. Can set per-method limits and usage plans."}
   {:q "What are API Gateway Usage Plans?"
    :a "Define throttling and quota limits for API keys. Used for monetization and rate limiting different customer tiers."}
   {:q "What is an API Gateway API Key?"
    :a "Alphanumeric string for identifying clients. Used with usage plans for access control and throttling."}
   {:q "What are API Gateway Authorizers?"
    :a "Lambda Authorizer (custom logic, bearer tokens) or Cognito User Pool Authorizer (OAuth/OIDC)."}
   {:q "What is API Gateway CORS?"
    :a "Cross-Origin Resource Sharing. Must enable for browser-based apps calling API from different domain."}
   {:q "What is API Gateway Canary Deployment?"
    :a "Route percentage of traffic to new deployment version. Test changes with subset of users before full rollout."}
   {:q "What are API Gateway WebSocket APIs?"
    :a "Persistent bidirectional connections. Routes messages based on message content. Used for chat, gaming, real-time dashboards."}
   {:q "What is API Gateway Edge-Optimized Endpoint?"
    :a "Uses CloudFront edge locations for global clients. Requests routed through nearest edge location."}
   {:q "What is API Gateway Regional Endpoint?"
    :a "Deployed in specific region. Use for clients in same region or with your own CDN."}
   {:q "What is API Gateway Private Endpoint?"
    :a "Only accessible from VPC via VPC Endpoint (PrivateLink). Not accessible from internet."}
   {:q "What is API Gateway Request Validation?"
    :a "Validates request parameters and body against JSON Schema before invoking backend. Reduces unnecessary backend calls."}
   {:q "What is API Gateway Logging and Monitoring?"
    :a "CloudWatch Logs (execution/access logs), CloudWatch Metrics, X-Ray tracing for distributed tracing."}])

(defn flashcards []
  [flashcard-component "AWS API Gateway Flashcards" cards])
