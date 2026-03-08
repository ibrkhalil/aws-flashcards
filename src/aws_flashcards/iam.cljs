(ns aws-flashcards.iam
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is AWS IAM?"
    :a "Identity and Access Management — controls who can authenticate (sign in) and authorize (have permissions) to use AWS resources."}
   {:q "What is an IAM User?"
    :a "A permanent identity representing a person or application with long-term credentials (username/password or access keys)."}
   {:q "What is an IAM Group?"
    :a "A collection of IAM users. Policies attached to a group apply to all users in it. Users can belong to multiple groups."}
   {:q "What is an IAM Role?"
    :a "A temporary identity with permissions that can be assumed by users, services, or applications. No long-term credentials."}
   {:q "What is an IAM Policy?"
    :a "A JSON document that defines permissions. It specifies what actions are allowed or denied on which resources."}
   {:q "What are the two types of IAM Policies?"
    :a "1. Identity-based: attached to users, groups, or roles.\n2. Resource-based: attached directly to a resource (e.g. S3 bucket policy)."}
   {:q "What is the Principle of Least Privilege?"
    :a "Grant only the minimum permissions necessary to perform a task — nothing more."}
   {:q "What is an IAM Policy's Effect field?"
    :a "Either 'Allow' or 'Deny'. Explicit Deny always overrides Allow."}
   {:q "What are IAM Access Keys?"
    :a "Long-term credentials (Access Key ID + Secret Access Key) used for programmatic access to AWS via CLI or SDK."}
   {:q "What is MFA in IAM?"
    :a "Multi-Factor Authentication — adds a second layer of security beyond username/password, using a virtual or hardware device."}
   {:q "What is an IAM Trust Policy?"
    :a "A resource-based policy on a role that defines which principals (users, services) are allowed to assume that role."}
   {:q "What is AWS STS?"
    :a "Security Token Service — issues temporary, limited-privilege credentials when a role is assumed."}
   {:q "What is an IAM Permission Boundary?"
    :a "A managed policy that caps the maximum permissions an identity-based policy can grant to a user or role."}
   {:q "What is the AWS Root Account?"
    :a "The account created with your email. Has full access to all services. Should be locked down and rarely used."}
   {:q "What is an Instance Profile?"
    :a "A container for an IAM role that can be attached to an EC2 instance, allowing it to call AWS services."}
   {:q "What does the IAM Policy 'Action' field define?"
    :a "The specific AWS service actions being allowed or denied, e.g. 's3:GetObject', 'ec2:DescribeInstances'."}
   {:q "What does the IAM Policy 'Resource' field define?"
    :a "The specific AWS resources the policy applies to, identified by ARN. Use '*' for all resources."}
   {:q "What is an ARN?"
    :a "Amazon Resource Name — a unique identifier for AWS resources. Format: arn:partition:service:region:account-id:resource"}
   {:q "What is IAM Policy Evaluation Logic?"
    :a "Default deny → check for explicit deny → check for explicit allow. Explicit deny always wins."}
   {:q "What is a Service Control Policy (SCP)?"
    :a "An AWS Organizations policy that sets maximum permission limits for accounts in an organization. Does not grant permissions."}])

(defn flashcards []
  [flashcard-component "AWS IAM Flashcards" cards])
