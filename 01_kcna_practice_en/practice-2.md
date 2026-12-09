## Question 1

Which of these technologies is incompatible with the Kubernetes Container Runtime Interface(CRI)?

- A. Containers said
- B. containerd
- C. CRY IT
- D. VirtualBox

## Question 2

What is particularly beneficial for automating the building, testing, and deployment of software applications, ensuring consistent and efficient delivery processes?

- A. Serverless Architectures
- B. Microservices
- C. CI/CD Pipelines
- D. Container Orchestration

## Question 3

In a managed public cloud Kubernetes service, which component is most closely associated with issues like a Load Balancer being stuck in a pending state?

- A. Cloud Controller Manager
- B. Kubernetes Scheduler
- C. Container Runtime
- D. Node Controller

## Question 4

In Kubernetes, which Pod Disruption Budget field specifies the minimum number of Pods that must be available during voluntary disruptions like node drains?

- A. minAvailable
- B. subMinimum
- C. disruption Threshold
- D. availablePods

## Question 5

When creating containers using multistage builds in Docker, what technique can you employ to reduce the size of the final container image?

- A. Minimise the number of environment variables used in the final stage
- B. Merge multiple container images into a single image using the "docker combine" command
- C. Use the "docker squash" command after building the container
- D. Utilise multiple build stages to discard unnecessary build artifacts and dependencies

## Question 6 (Oral)

In Kubernetes, what is the fundamental method for categorising and organising resources such as Pods or Services?

- A. ConfigMaps
- B. Labels
- C. Label Selectors
- D. Annotations

## Question 7

What is the primary purpose of the Container Runtime Interface (CRI) in Kubernetes?

- A. To provide a standard for implementing container runtimes compatible with Kubernetes
- B. To manage networking and communication between containers
- C. To schedule and distribute containers across nodes in the cluster
- D. To monitor and log container performance and resource usage

## Question 8

During a debugging session, you need to quickly run a temporary Pod named 'debug-pod' that you can access to test network connectivity, using the 'busybox' image. Which method is the QUICKEST to start this Pod?

- A. Run the command: kubectl run debug-pod --image=busybox -- sleep infinity
- B. Run the command: 'kubectl create pod debug-pod --image=busybox'
- C. Write a YAML manifest for the Pod from scratch and apply it using 'kubectl apply'
- D. Find a Pod manifest example in the Kubernetes documentation, modify it to set the name, image and command, save it to a file, and apply it

## Question 9

If the container runtime becomes non-functional on a Kubernetes node, what is the primary impact?

- A. All existing pods on the node will immediately enter a terminated state
- B. The kubelet loses its capability to initiate new pod execution
- C. The Kubernetes control plane will automatically delete the affected node
- D. Network connectivity between pods across different nodes will be disrupted

## Question 10

When managing Kubernetes objects, which feature is exclusively designed to hold non-identifying metadata for external usage?

- A. Annotations
- B. Define custom metrics for Horizontal Pod Autoscaling
- C. Configure network policies for ingress control
- D. Set node affinity rules for workload distribution

## Question 11

What layer of a software architecture is primarily targeted by OpenTracing and OpenTelemetry for monitoring and observability?

- A. Infrastructure
- B. Network
- C. Application
- D. Data Storage

## Question 12

In Kubernetes, what is a Service primarily used for?

- A. Executing batch jobs on a schedule
- B. Exposing an application running on a set of Pods as a network service
- C. Managing persistent storage for applications
- D. Automating the deployment and scaling of applications

## Question 13

When using kubectl to monitor and track the progress of a deployment rollout in Kubernetes, which command or option should you use?

- A. kubectl rollout status deployment/<deployment-name>
- B. kubectl get rollout <deployment-name>
- C. kubectl monitor deployment/<deployment-name>
- D. kubectl track rollout <deployment-name>

## Question 14

What is a reason to manually create Kubernetes Endpoints for a Service?

- A. To enable automatic load balancing between Pods using labels
- B. To define a Service that does not use selectors to map to backend Pods
- C. To allow the Service to automatically discover Pods across multiple namespaces
- D. To configure network policies for a headless Service

## Question 15

You want to track the current queue length of pending jobs in a worker service using Prometheus. Which metric type is most appropriate?

- A. Counter
- B. Gauge
- C. Histogram
- D. Summary

## Question 16

In Kubernetes, which two types of resources are used to expose applications to external traffic, including options like ClusterIP, NodePort, and Load Balancer?

- A. Pods and Nodes
- B. Deployments and StatefulSets
- C. Services and Ingress
- D. Volumes and PersistentVolumes

## Question 17

In a standard Prometheus server, what is the primary role of the built-in Time Series Database (TSDB)?

- A. Collect metrics from instrumented applications and exporters over HTTP endpoints
- B. Store, index, and compress scraped samples as time series on local disk for efficient querying and retention
- C. Evaluate alerting and recording rules on the collected metrics and send notifications
- D. Render dashboards and graphs for visualizing metrics over time

## Question 18

What are the four types of Kubernetes Services?

- A. ClusterIP, NodePort, Load Balancer, ExternalName
- B. ClusterIP, NodeLink, Load Balancer, InternalName
- C. ClusterIP, NodePort, DataBalancer, ExternalName
- D. ClusterNode, NodePort, Load Balancer, ExternalName

## Question 19

You are designing a multi-cloud Kubernetes platform that must support provisioning volumes from different cloud providers and on-premises arrays using the same workflow. How does the Container Storage Interface (CSI) specification help achieve this goal?

- A. CSI forces all storage backends to expose the same performance characteristics across clouds
- B. CSI defines a common storage interface so different vendors' drivers can be consumed through the same Kubernetes primitives
- C. CSI automatically replicates data between different storage backends to provide disaster recovery
- D. CSI replaces the need for PersistentVolume and PersistentVolume Claim resources by using ConfigMaps instead

## Question 20

Which statement best characterizes a JWT (JSON Web Token)?

- A. A configuration file describing Kubernetes deployments
- B. A cryptographically signed token that carries user identity claims
- C. A file that stores system logs from Kubernetes components
- D. A manifest describing the contents of a container image

## Question 21

In Kubernetes, which of these scenarios is optimally managed by a StatefulSet?

- A. Processing a batch of data that runs once and then terminates
- B. Applications requiring persistent storage and stable network identities for every pod
- C. A stateless web application that scales horizontally
- D. Running a logging agent on every node in the cluster

## Question 22

OpenID Connect (OIDC) is an authentication layer built on top of which protocol?

- A. SSH
- B. OAuth 2.0
- C. SAML
- D. Kerberos

## Question 23

A DevOps team needs to implement namespace-level constraints for cluster resources including CPU, memory, persistent volume claims, and services in Kubernetes. Which Kubernetes API object should be applied to enforce these aggregate limits?

- A. LimitRange
- B. ResourceClass
- C. Resource Quota
- D. NamespacePolicy

## Question 24

In the context of Kubernetes, what is the primary use of the Open Policy Agent (OPA)?

- A. For load balancing and traffic management
- B. For validating and enforcing policies and requests
- C. For monitoring and logging container performance
- D. For managing persistent storage and volumes

## Question 25

Which of the following is a defining characteristic of a StatefulSet in Kubernetes?

- A. It ensures that a pod is restarted if it exits with an error.
- B. It allows for scaling the number of pods up and down.
- C. It provides each pod with a stable hostname and persistent storage.
- D. It can schedule pods across multiple availability zones.

## Question 26

In a CNCF project, what is the primary role of governance?

- A. Define and document how project decisions are made and who has authority in the community
- B. Manage the CNCF foundation's legal and financial obligations to its members
- C. Operate the physical infrastructure of all Kubernetes clusters running the project in production
- D. Decide which vendors are allowed to sell commercial support for the project

## Question 27

Which Kubernetes control plane component is responsible for performing pod scheduling steps such as filtering nodes, scoring them, and binding a Pod to the chosen Node?

- A. kube apiserver
- B. kube-controller-manager
- C. kube-scheduler
- D. kubelet

## Question 28

What does "SIG" stand for in the context of Kubernetes projects?

- A. Special Interest Group
- B. Service Implementation Guide
- C. System Integration Gateway
- D. Security Inspection Group

## Question 29

When you want your Kubernetes pods to prefer being scheduled on nodes that have the label disktype=nvme, but still allow them to run elsewhere if those nodes are unavailable, which scheduling strategy is most appropriate?

- A. Node Affinity with Required During SchedulingIgnored During Execution
- B. Pod Anti-Affinity with Preferred During Scheduling
- C. Node Affinity with Preferred During SchedulingIgnored During Execution
- D. NodeSelector

## Question 30

What primary advantage do collaborative gatherings provide in the cloud-native community?

- A. They ensure technology standardization across organizations
- B. They improve individual coding abilities through structured tutorials
- C. They foster teamwork by facilitating idea sharing and professional relationship building
- D. They reduce operational costs by leveraging community resources

## Question 31

Which Kubernetes resource is most useful for running tasks on a predefined schedule?

- A. DaemonSet
- B. Deployment
- C. CronJob
- D. StatefulSet

## Question 32

Which Kubernetes resource is responsible for dynamically autoscaling the resources (like CPU and memory) of pods?

- A. Horizontal Pod Autoscaler
- B. Cluster Autoscaler
- C. Vertical Pod Autoscaler
- D. Resource Quota

## Question 33

In Kubernetes, which component is a part of the node infrastructure rather than the control plane?

- A. etcd
- B. kube proxy
- C. api-server
- D. kube scheduler

## Question 34

Which Kubernetes autoscaling solution has the capability to scale workloads down to zero pods?

- A. Horizontal Pod Autoscaler
- B. Cluster Autoscaler
- C. Vertical Pod Autoscaler
- D. Kubernetes Event-Driven Autoscaling (KEDA)

## Question 35

In the context of etcd used in Kubernetes, what is the significance of the 1.5MB size limit for etcd?

- A. It is the maximum size for the etcd database file
- B. It represents the optimal size for a single etcd node in a cluster
- C. It is the recommended maximum size for an individual value stored in etcd
- D. It signifies the total storage capacity available for all keys in etcd

## Question 36

In the world of software development and continuous integration, what tool is widely used for automating building, testing, and deploying applications?

- A. Kubernetes
- B. Docker
- C. Jenkins
- D. Git

## Question 37

Your team has a single Helm chart for a web API, with separate values files for 'dev', 'staging', and 'prod'. You want Argo CD to manage three Applications (one per environment), all generated from a single Git definition, and you want to promote changes simply by updating Git. How does using an ApplicationSet with a Helm generator help achieve this?

- A. It allows you to define one Application that automatically switches between values files based on pod annotations
- B. It lets you define one ApplicationSet template and generate three Applications by referencing the different Helm values files for each environment
- C. It converts your Helm chart into plain YAML and stores it back into Git for each environment
- D. It enables Argo CD to ignore Git and pull the Helm chart directly from a running cluster

## Question 38

A cloud engineering team is designing a Kubernetes-based platform for a healthcare application that requires granular traffic control, including blue-green deployments and real-time integration with a security service like a Web Application Firewall. Which capability specific to Gateway API makes it superior to standard Ingress for meeting these requirements?

- A. Path routing using annotations on Ingress controllers
- B. Advanced traffic management features and traffic splitting
- C. Role-based access control for cluster resource management
- D. Exposing applications externally via a Service resource

## Question 39

Why would a platform team use an Argo CD ApplicationSet with a Helm generator instead of defining separate Argo CD Applications for each cluster environment manually?

- A. To completely replace Helm and render raw Kubernetes manifests without using charts
- B. To dynamically create multiple Argo CD Applications from a single Helm chart using different values per environment
- C. To allow Argo CD to install and manage the Helm CLI on all developer laptops
- D. To ensure that Helm charts can only be deployed to a single cluster at a time

## Question 40

In Kubernetes, which API resource is specifically designed to control ingress and egress traffic to and from pods at the network layer?

- A. Service
- B. Ingress
- C. NetworkPolicy
- D. PodDisruptionBudget

## Question 41

What Kubernetes object type is designed to enforce a memory ceiling for the aggregate usage of Pods in a namespace?

- A. Resource Quota
- B. HorizontalPodAutoscaler
- C. LimitRange
- D. Namespace

## Question 42

What is the role of the HTTPRoute GatewayAPI Resource?

- A. Defining rules for routing HTTP requests to backend services based on host, path, or headers
- B. Providing the network infrastructure and listener configuration for accepting incoming traffic
- C. Defining a reusable class of Gateways that share the same configuration and behavior
- D. Granting permissions for resources to reference services and secrets across namespaces

## Question 43

In a Kubernetes namespace where no LimitRange objects exist, you apply a Pod manifest that explicitly sets resources.limits for each container. What will be the outcome?

- A. The Pod is rejected because a LimitRange is required to define any container limits
- B. The Pod is created and uses the explicitly specified limits without any defaulting from LimitRange
- C. The Pod is created but Kubernetes silently ignores the container limits because no LimitRange exists
- D. The Pod is created and Kubernetes automatically creates a LimitRange in the namespace to store the limits

## Question 44

What is the primary characteristic of the Baseline Pod Security Standard in Kubernetes?

- A. The most stringent policy that disallows privilege escalation and enforces non-root operation
- B. A lenient policy that allows all capabilities but isolates host namespaces
- C. The most relaxed policy that enables unrestricted privileges and host access
- D. An intermediate approach that mitigates known privilege escalations while facilitating typical workloads

## Question 45

Which of the following is NOT something you can do with Kubernetes Pods?

- A. Attach an empty Dir volume to a Pod for scratch storage
- B. Run multiple containers in a single Pod that share the same IP address and volumes
- C. Create and manage pods via Deployments/StatefulSets and DaemonSets
- D. Scale a Pod by setting a replicas count on the Pod specification

## Question 46

Kubernetes Security Profiles, such as PodSecurity Policies (PSP) and Kyverno, are essential for enforcing security standards in a Kubernetes environment. Which of the following best describes the primary function of these Kubernetes Security Profiles?

- A. Orchestrating container deployment and scaling at the cluster level
- B. Defining and enforcing security settings at the pod level
- C. Managing node-level security configurations
- D. Automating the deployment and management of network policies

## Question 47

Which of the following groupings exclusively consists of valid Kubernetes container restart policies?

- A. Always, OnFailure, Never
- B. Occasionally, Regularly, Always
- C. Once, Repeatedly, Never
- D. Frequently, Sometimes, Always

## Question 48

For a Kubernetes cluster hosting independent HTTP services needing centralized access, path-specific routing, and shared TLS termination, which resource manages these requirements?

- A. ClusterIP Service
- B. Ingress
- C. NodePort Service
- D. Service Mesh (e.g., Istio)

## Question 49

What is a primary reason to use a DaemonSet in Kubernetes rather than a Deployment?

- A. To create multiple replicas of a pod that can be scaled dynamically
- B. To assign unique persistent volumes to each pod instance
- C. To ensure that a pod is running on every node for infrastructure-level tasks
- D. To automatically restart failed pods and manage service discovery

## Question 50

To securely store a TLS certificate and private key as a Kubernetes secret of type 'tis', which kubectl command should be used?

- A. kubectl create secret tls my-tls --cert=server.crt --key=server.key
- B. kubectl create tls-secret my-tls --certificate=server.crt --private-key=server.key
- C. kubectl create secret generic my-tls --tls-cert=server.crt --tis-key=server.key
- D. kubectl create secret tls my-tls --file=server.crt --file=server.key

## Question 51

During voluntary Kubernetes node maintenance, which Pod Disruption Budget field is the best design choice to ensure 60% of Pods remain available when the deployment has 10 replicas?

- A. maxUnavailable: 41%
- B. minAvailable: 60%
- C. requiredPods: 6
- D. availabilityThreshold: 60

## Question 52

What is the primary function of the kubectl top command in Kubernetes?

- A. To display the resource usage of nodes and pods in the cluster
- B. To show the top-level Kubernetes objects in a namespace
- C. To rank pods based on their resource allocation
- D. To display the highest priority pods in a cluster

## Question 53

In Kubernetes, which API maturity level is usually regarded as "safe enough" for general use, but still not fully guaranteed against breaking changes?

- A. Alpha
- B. Beta
- C. General Availability (GA)
- D. Deprecated

## Question 54

Which kubectl command is used to list all the API resources, such as Pods, Services, and Deployments, available in a Kubernetes cluster?

- A. kubectl get all
- B. kubectl api-resources
- C. kubectl describe resources
- D. kubectl list-apis

## Question 55

Which Kubernetes distribution, known for its minimal resource requirements and ease of installation, is particularly well-suited for lot and edge computing environments?

- A. OpenShift
- B. Docker Swarm
- C. k3s
- D. EKS

## Question 56

In the field of IT operations and software development, SRE stands for a discipline that emphasizes automation, continuous improvement, and a balanced approach to system reliability and features. What does SRE stand for?

- A. Systematic Review Engineering
- B. Software Runtime Environment
- C. Site Reliability Engineering
- D. Service Resource Engineering

## Question 57

Within a Helm chart structure, which file holds the default configuration settings that users can be customized during a helm upgrade operation?

- A. templates/service.yaml
- B. values.yaml
- C. Chart.yaml
- D. requirements.yaml

## Question 58

In a Kubernetes cluster, how are namespaces and labels primarily intended to be used when organizing and operating workloads?

- A. Namespaces are used to logically isolate resources within a cluster, while labels are key/value metadata used to group and select resources
- B. Namespaces are used to ensure pods from different deployments always run on different nodes, while labels are used only for grouping objects
- C. Namespaces are used exclusively for security isolation, while labels are used only to configure preferences
- D. Namespaces are reserved for system components, while labels are identifiers

## Question 59 (Oral)

In a multi-cluster Kubernetes environment requiring centralized network policy enforcement, which API enables platform teams to manage infrastructure bindings while allowing developers to declare routing rules (e.g., 'route api.example.com to backend-service')?

- A. NetworkPolicy
- B. Gateway API
- C. EndpointSlice
- D. ClusterClass

## Question 60

In a Kubernetes cluster, what does load balancing primarily refer to?

- A. Distributing incoming network traffic across multiple healthy Pods backing a Service
- B. Restarting failed Pods on a node to balance load
- C. Persisting application data across node restarts
- D. Distributing user access to the Kubernetes API

## Question 61

What is the primary function of the Kubelet in a Kubernetes cluster?

- A. It schedules pods to run on nodes
- B. It manages the lifecycle of containers on a node
- C. It exposes APIs for cluster management
- D. It balances network traffic among pods

## Question 62

When Kubernetes pods repeatedly fail with CrashLoopBackOff errors during a database migration, which diagnostic approach most efficiently isolates the root cause?

- A. Increase pod resource limits in the deployment manifest and redeploy
- B. Check kubelet service status on affected nodes using systemctl
- C. Review container environment variables using kubectl get configmap
- D. Analyze container exit codes and restart policies via kubectl describe pod

## Question 63 (Oral)

In Kubernetes RBAC, how do Role and ClusterRole differ when you are granting permissions to namespaced resources such as Pods or Secrets?

- A. A Role and a ClusterRole are identical for namespaced resources; only their names differ
- B. A Role is scoped to a single namespace, while a ClusterRole is cluster-scoped and can be reused across multiple namespaces via RoleBindings
- C. A Role can only reference cluster-scoped resources, while a ClusterRole can only reference namespaced resources
- D. A Role is for users and a ClusterRole is for service accounts

## Question 64

In service meshes, which project is commonly used to handle both incoming and outgoing traffic?

- A. HAProxy
- B. NGINX
- C. Traffic
- D. Envoy Proxy
