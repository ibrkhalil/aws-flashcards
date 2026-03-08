(ns aws-flashcards.lambda
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is AWS Lambda?"
    :a "A serverless compute service that runs code in response to events without provisioning or managing servers."}
   {:q "What is a Lambda Function?"
    :a "A piece of code deployed to Lambda with a handler function that processes events. Supports multiple runtimes (Node.js, Python, Java, etc.)."}
   {:q "What are Lambda Event Sources?"
    :a "Services that trigger Lambda: S3, DynamoDB, Kinesis, SNS, SQS, API Gateway, EventBridge, CloudWatch Events, etc."}
   {:q "What is Lambda Execution Role?"
    :a "An IAM role that grants the Lambda function permissions to access AWS services and resources."}
   {:q "What is Lambda Cold Start?"
    :a "Initial delay when Lambda initializes a new execution environment. Affects first invocation or after inactivity."}
   {:q "What is Lambda Concurrency?"
    :a "Number of function instances running simultaneously. Default limit is 1000 per region. Can set reserved concurrency."}
   {:q "What is Lambda Provisioned Concurrency?"
    :a "Keeps function instances initialized and ready to respond immediately, eliminating cold starts for critical workloads."}
   {:q "What is Lambda Timeout?"
    :a "Maximum execution time for a function. Default is 3 seconds, max is 15 minutes (900 seconds)."}
   {:q "What is Lambda Memory Configuration?"
    :a "Allocate 128MB to 10GB. CPU and network bandwidth scale proportionally with memory allocation."}
   {:q "What are Lambda Environment Variables?"
    :a "Key-value pairs to pass configuration to function code. Can be encrypted using KMS."}
   {:q "What is Lambda Layers?"
    :a "A way to package libraries, custom runtimes, or dependencies separately from function code for reuse across functions."}
   {:q "What is Lambda Versioning?"
    :a "Each deployment creates a new version (immutable). $LATEST is the current editable version."}
   {:q "What is Lambda Alias?"
    :a "A pointer to a specific Lambda version. Enables blue/green deployments and traffic shifting."}
   {:q "What is Lambda Event Source Mapping?"
    :a "Configuration that reads from streams (Kinesis, DynamoDB) or queues (SQS) and invokes Lambda with batches of records."}
   {:q "What is Lambda Destinations?"
    :a "Routes function results to targets (SQS, SNS, Lambda, EventBridge) on success or failure for async invocations."}
   {:q "What is Lambda Dead Letter Queue (DLQ)?"
    :a "An SQS queue or SNS topic that receives failed async invocations after retries are exhausted."}
   {:q "What are Lambda Invocation Types?"
    :a "Synchronous (RequestResponse), Asynchronous (Event), Poll-based (stream/queue event sources)."}
   {:q "What is Lambda Container Image Support?"
    :a "Deploy functions as container images (up to 10GB) instead of zip files, using Docker/OCI images."}
   {:q "What is Lambda@Edge?"
    :a "Runs Lambda functions at CloudFront edge locations for low-latency customization of content delivery."}
   {:q "What is Lambda Pricing Model?"
    :a "Pay per request and compute time (GB-seconds). Free tier: 1M requests and 400K GB-seconds per month."}])

(defn flashcards []
  [flashcard-component "AWS Lambda Flashcards" cards])
