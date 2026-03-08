(ns aws-flashcards.ecs
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon ECS?"
    :a "Elastic Container Service — fully managed container orchestration. Run Docker containers on EC2 or Fargate. Integrates with AWS services."}
   {:q "What is an ECS Task Definition?"
    :a "Blueprint for application. Defines containers, images, CPU/memory, networking, IAM roles, logging. Like Dockerfile for group of containers."}
   {:q "What is an ECS Task?"
    :a "Instance of task definition. One or more containers running together. Ephemeral, can be started/stopped."}
   {:q "What is an ECS Service?"
    :a "Maintains desired number of tasks. Auto-recovery, load balancing, scaling. Long-running applications."}
   {:q "What is an ECS Cluster?"
    :a "Logical grouping of tasks or services. Can mix EC2 and Fargate launch types. Regional resource."}
   {:q "What is ECS Launch Type: EC2?"
    :a "Run containers on EC2 instances you manage. More control, less expensive. Responsible for instance provisioning, patching."}
   {:q "What is ECS Launch Type: Fargate?"
    :a "Serverless compute for containers. AWS manages infrastructure. Pay per task. No EC2 instances to manage."}
   {:q "What is ECS Task IAM Role?"
    :a "IAM role for task to access AWS services. Each task can have different role. Best practice for least privilege."}
   {:q "What is ECS Task Placement Strategy?"
    :a "Algorithm for placing tasks on EC2 instances: binpack (maximize resource use), random, spread (across AZs). EC2 launch type only."}
   {:q "What is ECS Task Placement Constraint?"
    :a "Rules for task placement: distinctInstance (one task per instance), memberOf (instances matching expression). EC2 only."}
   {:q "What is ECS Service Auto Scaling?"
    :a "Scale task count based on CloudWatch metrics. Target tracking, step scaling, scheduled scaling. Independent of EC2 auto scaling."}
   {:q "What is ECS Service Load Balancing?"
    :a "ALB or NLB distributes traffic across tasks. Dynamic port mapping. ALB preferred for HTTP/HTTPS."}
   {:q "What is ECS Dynamic Port Mapping?"
    :a "Container port mapped to random host port. Allows multiple tasks of same service on one instance. Requires ALB/NLB."}
   {:q "What is Amazon ECR?"
    :a "Elastic Container Registry — managed Docker registry. Store, manage, deploy container images. Integrated with ECS/EKS."}
   {:q "What is ECS Task Networking?"
    :a "awsvpc (each task gets ENI), bridge (Docker default), host (no network isolation). awsvpc required for Fargate."}
   {:q "What is ECS Exec?"
    :a "Interactive shell into running container. Debug production issues. Uses SSM Session Manager. Like docker exec."}
   {:q "What is ECS Service Discovery?"
    :a "Automatically register tasks with Route 53. DNS-based or API-based. Enables inter-service communication."}
   {:q "What is Amazon EKS?"
    :a "Elastic Kubernetes Service — managed Kubernetes. Alternative to ECS. Use when you need Kubernetes features or portability."}
   {:q "What is ECS vs EKS?"
    :a "ECS: AWS-native, simpler, tightly integrated. EKS: Kubernetes, portable, more complex, larger ecosystem."}
   {:q "What is ECS Capacity Provider?"
    :a "Strategy for task placement and scaling. Fargate, Fargate Spot, or EC2 Auto Scaling group. Mix multiple providers for cost optimization."}])

(defn flashcards []
  [flashcard-component "AWS ECS Flashcards" cards])
