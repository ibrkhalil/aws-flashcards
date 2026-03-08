(ns aws-flashcards.cognito
  (:require [aws-flashcards.flashcard :refer [flashcard-component]]))

(def cards
  [{:q "What is Amazon Cognito?"
    :a "Identity service providing user sign-up, sign-in, and access control for web/mobile apps. Two main components: User Pools and Identity Pools."}
   {:q "What is a Cognito User Pool?"
    :a "User directory for sign-up/sign-in. Handles authentication, returns JWT tokens. Built-in UI, MFA, password policies."}
   {:q "What is a Cognito Identity Pool (Federated Identities)?"
    :a "Provides AWS credentials for accessing AWS services. Supports authenticated and unauthenticated users. Exchanges tokens for temp AWS credentials."}
   {:q "What are Cognito User Pool Tokens?"
    :a "JWT tokens: ID token (user identity claims), Access token (authorize API access), Refresh token (get new tokens)."}
   {:q "What is Cognito User Pool MFA?"
    :a "Multi-Factor Authentication: SMS, TOTP (authenticator apps), or both. Can be optional or required for all users."}
   {:q "What are Cognito User Pool Triggers?"
    :a "Lambda functions invoked at key points: pre-signup, post-confirmation, pre-authentication, post-authentication, pre-token-generation, etc."}
   {:q "What is Cognito Hosted UI?"
    :a "Built-in customizable login pages. Handles OAuth 2.0 flows. Quick setup without building custom UI."}
   {:q "What are Cognito Identity Providers?"
    :a "External identity providers: Social (Google, Facebook, Amazon), SAML, OpenID Connect (OIDC), or User Pool itself."}
   {:q "What is Cognito Sync?"
    :a "Deprecated service for syncing user data across devices. Replaced by AWS AppSync for most use cases."}
   {:q "What is Cognito User Pool vs Identity Pool?"
    :a "User Pool: authentication (who you are). Identity Pool: authorization (AWS access). Often used together."}
   {:q "What is Cognito User Migration?"
    :a "Use Lambda trigger to migrate users from existing user directory during first sign-in. Seamless migration."}
   {:q "What are Cognito Groups?"
    :a "Organize users in User Pool. Assign IAM roles to groups. Users inherit group's IAM role when getting AWS credentials."}
   {:q "What is Cognito Advanced Security?"
    :a "Detects compromised credentials, adaptive authentication, risk-based authentication. Blocks suspicious sign-ins."}
   {:q "What is Cognito OAuth 2.0 Flow?"
    :a "Authorization Code, Implicit, Client Credentials flows. Integrates with API Gateway, ALB for API protection."}
   {:q "What are Cognito App Clients?"
    :a "Applications that can call unauthenticated APIs. Each client has ID and optional secret. Configure allowed OAuth flows."}
   {:q "What is Cognito Resource Server?"
    :a "Defines custom scopes for OAuth 2.0. Protect your own APIs with fine-grained permissions."}
   {:q "What is Cognito Identity Pool IAM Roles?"
    :a "Define separate IAM roles for authenticated and unauthenticated users. Can have different roles per identity provider."}
   {:q "What is Cognito User Attributes?"
    :a "Standard (email, phone) or custom attributes. Some required, some mutable. Set at user creation or update."}
   {:q "What is Cognito Password Policy?"
    :a "Configure minimum length, require numbers, special chars, upper/lower case. Temporary password expiration."}
   {:q "What is Cognito Domain?"
    :a "Unique domain for Hosted UI and OAuth endpoints. Use Amazon domain or custom domain (requires ACM certificate)."}])

(defn flashcards []
  [flashcard-component "AWS Cognito Flashcards" cards])
