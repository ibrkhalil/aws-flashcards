(ns aws-flashcards.sqs-sns
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon SQS?"
    :a "Simple Queue Service — fully managed message queue for decoupling applications. Pull-based, distributed, reliable."}
   {:q "What are SQS Queue Types?"
    :a "Standard (unlimited throughput, at-least-once delivery, best-effort ordering) and FIFO (ordered, exactly-once, 300 TPS or 3000 with batching)."}
   {:q "What is SQS Message Retention?"
    :a "1 minute to 14 days. Default is 4 days. Messages deleted after retention period if not consumed."}
   {:q "What is SQS Visibility Timeout?"
    :a "Time message is invisible after consumer receives it. Default 30 sec, max 12 hours. Prevents duplicate processing."}
   {:q "What is SQS Long Polling?"
    :a "Wait for messages to arrive if queue empty (1-20 sec). Reduces API calls and cost. More efficient than short polling."}
   {:q "What is SQS Dead Letter Queue (DLQ)?"
    :a "Queue for messages that fail processing after max receives. Isolate problematic messages for debugging."}
   {:q "What is SQS Message Deduplication?"
    :a "FIFO only. Prevents duplicate messages within 5-minute deduplication interval. Uses deduplication ID or content-based."}
   {:q "What is SQS Message Delay?"
    :a "Delay delivery up to 15 minutes. Delay Queue (all messages) or per-message delay. Useful for scheduled processing."}
   {:q "What is Amazon SNS?"
    :a "Simple Notification Service — pub/sub messaging for fanout to multiple subscribers. Push-based, topics and subscriptions."}
   {:q "What are SNS Subscription Protocols?"
    :a "HTTP/HTTPS, Email, Email-JSON, SMS, SQS, Lambda, Kinesis Firehose, Platform application endpoints (mobile push)."}
   {:q "What is an SNS Topic?"
    :a "Communication channel for publishing messages. Subscribers receive messages published to topic. Access controlled by IAM/policies."}
   {:q "What is SNS Message Filtering?"
    :a "Subscribers receive only messages matching filter policy (JSON). Reduces unnecessary processing."}
   {:q "What is SNS FIFO Topics?"
    :a "Ordered message delivery, deduplication, fanout to SQS FIFO queues. Preserves order for message groups."}
   {:q "What is SNS Message Attributes?"
    :a "Metadata key-value pairs. Used for filtering. Don't count toward message size limit."}
   {:q "What is the difference between SQS and SNS?"
    :a "SQS: queue (pull), one consumer per message, decoupling. SNS: topic (push), fanout to multiple subscribers, notifications."}
   {:q "What is SNS + SQS Fanout Pattern?"
    :a "Publish to SNS topic, multiple SQS queues subscribe. Parallel asynchronous processing, message persistence."}
   {:q "What is SQS Batch Operations?"
    :a "Send, receive, or delete up to 10 messages in single API call. Reduces cost and increases throughput."}
   {:q "What is SQS Message Size?"
    :a "Max 256KB per message. For larger, use Extended Client Library (stores in S3, sends reference)."}
   {:q "What is SNS Message Size?"
    :a "Max 256KB. HTTP/HTTPS gets full message. SMS limited to 140 bytes. Email has different limits."}
   {:q "What is SQS/SNS Encryption?"
    :a "At rest: KMS encryption. In transit: HTTPS. SQS/SNS handle encryption/decryption transparently."}])

(defn flashcards []
  [flashcard-component "AWS SQS/SNS Flashcards" cards])
