(ns aws-flashcards.code-services
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is AWS CodeCommit?"
    :a "Fully managed source control service hosting secure Git repositories. Alternative to GitHub/GitLab."}
   {:q "What is AWS CodeBuild?"
    :a "Fully managed build service that compiles code, runs tests, and produces deployable artifacts. Pay per build minute."}
   {:q "What is AWS CodeDeploy?"
    :a "Automated deployment service for EC2, Lambda, ECS, and on-premises servers. Supports blue/green and rolling deployments."}
   {:q "What is AWS CodePipeline?"
    :a "Continuous delivery service that orchestrates build, test, and deploy phases. Integrates with CodeCommit, CodeBuild, CodeDeploy."}
   {:q "What is a CodePipeline Stage?"
    :a "A phase in the pipeline (Source, Build, Test, Deploy). Contains one or more actions that run in sequence or parallel."}
   {:q "What is a CodePipeline Artifact?"
    :a "Output from one action stored in S3, passed as input to next action. Examples: source code, built application."}
   {:q "What is CodeBuild buildspec.yml?"
    :a "YAML file defining build commands and settings. Located in source root or specified in CodeBuild project."}
   {:q "What are CodeBuild Build Phases?"
    :a "install (runtime), pre_build (commands before build), build (actual build), post_build (commands after). Also artifacts section."}
   {:q "What are CodeDeploy Deployment Strategies?"
    :a "In-place (update existing instances), Blue/Green (new instances, swap traffic), Rolling (gradual batch updates)."}
   {:q "What is a CodeDeploy AppSpec File?"
    :a "Defines deployment actions. For EC2: appspec.yml with hooks. For Lambda: appspec.yml or JSON with traffic shifting."}
   {:q "What are CodeDeploy Lifecycle Hooks?"
    :a "ApplicationStop, BeforeInstall, AfterInstall, ApplicationStart, ValidateService. Run scripts at each phase."}
   {:q "What is CodeDeploy Deployment Group?"
    :a "Set of instances or Lambda functions targeted for deployment. Uses tags, ASGs, or instance IDs."}
   {:q "What is AWS CodeArtifact?"
    :a "Managed artifact repository for software packages. Supports npm, Maven, pip, NuGet. Integrates with CodeBuild."}
   {:q "What is AWS CodeStar?"
    :a "Unified interface for managing development projects. Quickly sets up CI/CD pipeline with CodeCommit, CodeBuild, CodeDeploy."}
   {:q "What is CodeCommit Authentication?"
    :a "HTTPS (Git credentials or credential helper), SSH keys, or temporary credentials via STS."}
   {:q "What are CodeBuild Environment Types?"
    :a "Linux, Windows, or custom Docker images. Choose compute type (small to 2xlarge) based on build requirements."}
   {:q "What is CodeBuild VPC Configuration?"
    :a "Run builds in VPC to access private resources (RDS, ElastiCache). Specify VPC, subnets, security groups."}
   {:q "What is CodeDeploy Rollback?"
    :a "Automatic or manual rollback on deployment failure or alarm threshold breach. Redeploys last known good revision."}
   {:q "What is CodePipeline Source Integration?"
    :a "CodeCommit, GitHub, GitLab, S3, ECR, Bitbucket. Triggers pipeline on repository changes."}
   {:q "What is CodePipeline Manual Approval?"
    :a "Pauses pipeline for human approval before proceeding to next stage. SNS notification sent to approvers."}])

(defn flashcards []
  [flashcard-component "AWS Code Services Flashcards" cards])
