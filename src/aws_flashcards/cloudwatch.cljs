(ns aws-flashcards.cloudwatch
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon CloudWatch?"
    :a "Monitoring and observability service for AWS resources and applications. Collects logs, metrics, and events."}
   {:q "What are CloudWatch Metrics?"
    :a "Time-ordered data points representing resource performance. Examples: CPU utilization, network traffic, custom app metrics."}
   {:q "What are CloudWatch Alarms?"
    :a "Watch metrics and trigger actions when thresholds are breached. Actions: SNS, Auto Scaling, EC2 actions."}
   {:q "What is CloudWatch Logs?"
    :a "Centralized storage and analysis of log files from EC2, Lambda, CloudTrail, and custom applications."}
   {:q "What is a CloudWatch Log Group?"
    :a "Container for log streams that share retention, monitoring, and access control settings."}
   {:q "What is a CloudWatch Log Stream?"
    :a "Sequence of log events from the same source (e.g., a specific instance or Lambda function)."}
   {:q "What is CloudWatch Logs Insights?"
    :a "Interactive query and analysis tool for CloudWatch Logs using a purpose-built query language."}
   {:q "What is CloudWatch Events / EventBridge?"
    :a "Event bus for near real-time stream of system events. Triggers targets (Lambda, SNS, SQS) based on patterns."}
   {:q "What is CloudWatch Agent?"
    :a "Installed on EC2/on-premises to collect system-level metrics (memory, disk) and custom logs."}
   {:q "What are CloudWatch Custom Metrics?"
    :a "User-defined metrics published to CloudWatch using PutMetricData API. Can have custom dimensions and resolution."}
   {:q "What is CloudWatch Dashboard?"
    :a "Customizable home page for monitoring resources in a single view with graphs and numbers."}
   {:q "What is CloudWatch Metric Resolution?"
    :a "Standard: 1-minute. High Resolution: down to 1-second granularity for detailed monitoring."}
   {:q "What are CloudWatch Alarm States?"
    :a "OK (within threshold), ALARM (breached threshold), INSUFFICIENT_DATA (not enough data)."}
   {:q "What is CloudWatch Logs Retention?"
    :a "Configurable from 1 day to 10 years, or indefinite. Helps manage costs."}
   {:q "What is CloudWatch Contributor Insights?"
    :a "Analyzes log data to find top contributors (e.g., heaviest network users, bad hosts)."}
   {:q "What is CloudWatch Synthetics?"
    :a "Canaries that monitor endpoints and APIs. Runs scripts to check availability and latency."}
   {:q "What is CloudWatch Metric Math?"
    :a "Perform calculations on multiple metrics in real-time. Example: error rate = errors / total requests."}
   {:q "What is CloudWatch Anomaly Detection?"
    :a "Uses machine learning to create expected metric patterns and detect anomalies automatically."}
   {:q "What is CloudWatch ServiceLens?"
    :a "Integrates traces, metrics, and logs to provide complete view of application performance (uses X-Ray)."}
   {:q "What is the difference between CloudWatch and CloudTrail?"
    :a "CloudWatch: performance monitoring, logs, metrics. CloudTrail: API call auditing, who did what when."}])

(defn flashcards []
  [flashcard-component "AWS CloudWatch Flashcards" cards])
