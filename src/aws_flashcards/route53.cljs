(ns aws-flashcards.route53
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon Route 53?"
    :a "Highly available and scalable DNS web service. Register domains, route traffic, check health of resources."}
   {:q "What are Route 53 Routing Policies?"
    :a "Simple, Weighted, Latency, Failover, Geolocation, Geoproximity, Multivalue Answer, IP-based."}
   {:q "What is Route 53 Simple Routing?"
    :a "Default routing. Maps domain to single resource. Can specify multiple IPs (random selection). No health checks."}
   {:q "What is Route 53 Weighted Routing?"
    :a "Route traffic to multiple resources in specified proportions. A/B testing, gradual deployments. Weights 0-255."}
   {:q "What is Route 53 Latency Routing?"
    :a "Route to resource with lowest latency from user's location. Evaluates latency to AWS regions."}
   {:q "What is Route 53 Failover Routing?"
    :a "Active-passive failover. Primary resource, secondary for disaster recovery. Requires health checks."}
   {:q "What is Route 53 Geolocation Routing?"
    :a "Route based on user's geographic location. Content localization, compliance. Can set default location."}
   {:q "What is Route 53 Geoproximity Routing?"
    :a "Route based on geographic location of users and resources. Bias value shifts traffic toward/away from resource."}
   {:q "What is Route 53 Multivalue Answer?"
    :a "Return multiple healthy IPs. Client chooses one. Up to 8 healthy records. Like simple with health checks."}
   {:q "What is Route 53 Health Check?"
    :a "Monitors endpoint or calculated health. HTTP, HTTPS, TCP. Alarm on failure, integrates with CloudWatch."}
   {:q "What are Route 53 Health Check Types?"
    :a "Endpoint (monitor IP/domain), Calculated (combine multiple checks), CloudWatch Alarm (based on metrics)."}
   {:q "What is Route 53 Hosted Zone?"
    :a "Container for DNS records for a domain. Public (internet) or Private (VPC). $0.50/month per zone."}
   {:q "What is Route 53 Alias Record?"
    :a "Route 53-specific extension to DNS. Points to AWS resource (ALB, CloudFront, S3). Free queries, automatic updates."}
   {:q "What is the difference between Alias and CNAME?"
    :a "Alias: works at zone apex, free, automatic IP updates. CNAME: doesn't work at apex, charged, manual updates."}
   {:q "What are Route 53 Record Types?"
    :a "A (IPv4), AAAA (IPv6), CNAME (alias to domain), Alias (AWS resource), MX (mail), TXT, NS, SOA, etc."}
   {:q "What is Route 53 Traffic Flow?"
    :a "Visual editor for complex routing policies. Combines multiple routing types. Version control for configurations."}
   {:q "What is Route 53 Private Hosted Zone?"
    :a "DNS for resources within VPC. Not accessible from internet. Must enable DNS resolution/hostnames in VPC."}
   {:q "What is Route 53 Split-View DNS?"
    :a "Same domain in public and private hosted zones. Different responses for internal vs external queries."}
   {:q "What is Route 53 TTL?"
    :a "Time To Live — how long DNS resolver caches record. Lower TTL = faster propagation, more queries. Default 300 seconds."}
   {:q "What is Route 53 DNSSEC?"
    :a "Domain Name System Security Extensions. Protects against DNS spoofing. Sign DNS responses cryptographically."}])

(defn flashcards []
  [flashcard-component "AWS Route 53 Flashcards" cards])
