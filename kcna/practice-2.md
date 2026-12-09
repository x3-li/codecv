Q1:
Which of these technologies is incompatible with the Kubernetes Container Runtime Interface(CRI)?
- Containers said
- containerd
- CRY IT
- VirtualBox


question 2:

What is particularly beneficial for automating the building, testing, and deployment of software applications, ensuring consistent and efficient delivery processes?

- Serverless Architectures
- Microservices
- CI/CD Pipelines
- Container Orchestration

Question 3:
In a managed public cloud Kubernetes service, which component is most closely associated with issues like a Load Balancer being stuck in a pending state?

- Cloud Controller Manager
- Kubernetes Scheduler
- Container Runtime
- Node Controller

question 4:

In Kubernetes, which Pod Disruption Budget field specifies the minimum number of Pods that must be available during voluntary disruptions like node drains?

- minAvailable
- subMinimum
- disruption Threshold
- availablePods

Question 5:
When creating containers using multistage builds in Docker, what technique can you employ to reduce the size of the final container image?

- Minimise the number of environment variables used in the final stage
- Merge multiple container images into a single image using the "docker combine" command
- Use the "docker squash" command after building the container
- Utilise multiple build stages to discard unnecessary build artifacts and dependencies


Oral question 6:

In Kubernetes, what is the fundamental method for categorising and organising resources such as Pods or Services?

- ConfigMaps
- Labels
- Label Selectors
- Annotations

Question 7:

What is the primary purpose of the Container Runtime Interface (CRI) in Kubernetes?

- To provide a standard for implementing container runtimes compatible with Kubernetes
- To manage networking and communication between containers
- To schedule and distribute containers across nodes in the cluster
- To monitor and log container performance and resource usage


Question 8:

During a debugging session, you need to quickly run a temporary Pod named 'debug-pod' that you can access to test network connectivity, using the 'busybox' image. Which method is the QUICKEST to start this Pod?

Run the command: kubectl run debug-pod --image=busybox -- sleep infinity
Run the command: 'kubectl create pod debug-pod --image=busybox'
Write a YAML manifest for the Pod from scratch and apply it using 'kubectl apply'
Find a Pod manifest example in the Kubernetes documentation, modify it to set the name, image and command, save it to a file, and apply it


Question 9:
If the container runtime becomes non-functional on a Kubernetes node, what is the primary impact?

All existing pods on the node will immediately enter a terminated state
The kubelet loses its capability to initiate new pod execution
The Kubernetes control plane will automatically delete the affected node
Network connectivity between pods across different nodes will be disrupted


Question 10:

When managing Kubernetes objects, which feature is exclusively designed to hold non-identifying metadata for external usage?

Annotations
Define custom metrics for Horizontal Pod Autoscaling
Configure network policies for ingress control
Set node affinity rules for workload distribution



Question 11:

What layer of a software architecture is primarily targeted by OpenTracing and OpenTelemetry for monitoring and observability?

Infrastructure
Network
Application
Data Storage


Question 12:

In Kubernetes, what is a Service primarily used for?

Executing batch jobs on a schedule
Exposing an application running on a set of Pods as a network service
Managing persistent storage for applications
Automating the deployment and scaling of applications


Question 13:

When using kubectl to monitor and track the progress of a deployment rollout in Kubernetes, which command or option should you use?

kubectl rollout status deployment/<deployment-name>
kubectl get rollout <deployment-name>
kubectl monitor deployment/<deployment-name>
kubectl track rollout <deployment-name>


Question 14:

What is a reason to manually create Kubernetes Endpoints for a Service?

To enable automatic load balancing between Pods using labels
To define a Service that does not use selectors to map to backend Pods
To allow the Service to automatically discover Pods across multiple namespaces
To configure network policies for a headless Service

Question 15:

You want to track the current queue length of pending jobs in a worker service using Prometheus.
Which metric type is most appropriate?

Counter
Gauge
Histogram
Summary

Question 16

In Kubernetes, which two types of resources are used to expose applications to external traffic, including options like ClusterIP, NodePort, and Load Balancer?

Pods and Nodes
Deployments and StatefulSets
Services and Ingress
Volumes and PersistentVolumes


Question 17:

In a standard Prometheus server, what is the primary role of the built-in Time Series Database (TSDB)?

Collect metrics from instrumented applications and exporters over HTTP endpoints
Store, index, and compress scraped samples as time series on local disk for efficient querying and retention
Evaluate alerting and recording rules on the collected metrics and send notifications
Render dashboards and graphs for visualizing metrics over time



Question 18:

What are the four types of Kubernetes Services?

ClusterIP, NodePort, Load Balancer, ExternalName
ClusterIP, NodeLink, Load Balancer, InternalName
ClusterIP, NodePort, DataBalancer, ExternalName
ClusterNode, NodePort, Load Balancer, ExternalName

Question 19:

You are designing a multi-cloud Kubernetes platform that must support provisioning volumes from different cloud providers and on-premises arrays using the same workflow. How does the Container Storage Interface (CSI) specification help achieve this goal?

CSI forces all storage backends to expose the same performance characteristics across clouds
CSI defines a common storage interface so different vendors' drivers can be consumed through the same Kubernetes primitives
CSI automatically replicates data between different storage backends to provide disaster recovery
CSI replaces the need for PersistentVolume and PersistentVolume Claim resources by using ConfigMaps instead


Question 20:

Which statement best characterizes a JWT (JSON Web Token)?

A configuration file describing Kubernetes deployments
A cryptographically signed token that carries user identity claims
A file that stores system logs from Kubernetes components
A manifest describing the contents of a container image


question 21:

In Kubernetes, which of these scenarios is optimally managed by a StatefulSet?

Processing a batch of data that runs once and then terminates
Applications requiring persistent storage and stable network identities for every pod
A stateless web application that scales horizontally
Running a logging agent on every node in the cluster

Question 22:

OpenID Connect (OIDC) is an authentication layer built on top of which protocol?

SSH
OAuth 2.0
SAML
Kerberos

question 23:

A DevOps team needs to implement namespace-level constraints for cluster resources including CPU, memory, persistent volume claims, and services in Kubernetes. Which Kubernetes API object should be applied to enforce these aggregate limits?

LimitRange
ResourceClass
Resource Quota
NamespacePolicy


Question 24:

In the context of Kubernetes, what is the primary use of the Open Policy Agent (OPA)?

For load balancing and traffic management
For validating and enforcing policies and requests
For monitoring and logging container performance
For managing persistent storage and volumes


question 25:

Which of the following is a defining characteristic of a StatefulSet in Kubernetes?

It ensures that a pod is restarted if it exits with an error.
It allows for scaling the number of pods up and down.
It provides each pod with a stable hostname and persistent storage.
It can schedule pods across multiple availability zones.



Question 26:

In a CNCF project, what is the primary role of governance?

Define and document how project decisions are made and who has authority in the community
Manage the CNCF foundation's legal and financial obligations to its members
Operate the physical infrastructure of all Kubernetes clusters running the project in production
Decide which vendors are allowed to sell commercial support for the project

question 27:

Which Kubernetes control plane component is responsible for performing pod scheduling steps such as filtering nodes, scoring them, and binding a Pod to the chosen Node?

kube apiserver
kube-controller-manager
kube-scheduler
kubelet



Question 28:

What does "SIG" stand for in the context of Kubernetes projects?

Special Interest Group
Service Implementation Guide
System Integration Gateway
Security Inspection Group


Question 29:

When you want your Kubernetes pods to prefer being scheduled on nodes that have the label disktype=nvme, but still allow them to run elsewhere if those nodes are unavailable, which scheduling strategy is most appropriate?

Node Affinity with Required During SchedulingIgnored During Execution
Pod Anti-Affinity with Preferred During Scheduling
Node Affinity with Preferred During SchedulingIgnored During Execution
NodeSelector



Question 30:

What primary advantage do collaborative gatherings provide in the cloud-native community?

They ensure technology standardization across organizations
They improve individual coding abilities through structured tutorials
They foster teamwork by facilitating idea sharing and professional relationship building
They reduce operational costs by leveraging community resources


Question 31:

Which Kubernetes resource is most useful for running tasks on a predefined schedule?

DaemonSet
Deployment
CronJob
StatefulSet


Question 32:

Which Kubernetes resource is responsible for dynamically autoscaling the resources (like CPU and memory) of pods?

Horizontal Pod Autoscaler
Cluster Autoscaler
Vertical Pod Autoscaler
Resource Quota


Question 33:

In Kubernetes, which component is a part of the node infrastructure rather than the control plane?

etcd
kube proxy
api-server
kube scheduler


Question 34:

Which Kubernetes autoscaling solution has the capability to scale workloads down to zero pods?

Horizontal Pod Autoscaler
Cluster Autoscaler
Vertical Pod Autoscaler
Kubernetes Event-Driven Autoscaling (KEDA)


Question 35:

In the context of etcd used in Kubernetes, what is the significance of the 1.5MB size limit for etcd?

It is the maximum size for the etcd database file
It represents the optimal size for a single etcd node in a cluster
It is the recommended maximum size for an individual value stored in etcd
It signifies the total storage capacity available for all keys in etcd


Question 36:

In the world of software development and continuous integration, what tool is widely used for automating building, testing, and deploying applications?

Kubernetes
Docker
Jenkins
Git


Question 37:

Your team has a single Helm chart for a web API, with separate values files for 'dev', 'staging', and 'prod'. You want Argo CD to manage three Applications (one per environment), all generated from a single Git definition, and you want to promote changes simply by updating Git. How does using an ApplicationSet with a Helm generator help achieve this?

It allows you to define one Application that automatically switches between values files based on pod annotations
It lets you define one ApplicationSet template and generate three Applications by referencing the different Helm values files for each environment
It converts your Helm chart into plain YAML and stores it back into Git for each environment
It enables Argo CD to ignore Git and pull the Helm chart directly from a running cluster

Question 38:
A cloud engineering team is designing a Kubernetes-based platform for a healthcare application that requires granular traffic control, including blue-green deployments and real-time integration with a security service like a Web Application Firewall. Which capability specific to Gateway API makes it superior to standard Ingress for meeting these requirements?

- Path routing using annotations on Ingress controllers
- Advanced traffic management features and traffic splitting
- Role-based access control for cluster resource management
- Exposing applications externally via a Service resource



Question 39:

Why would a platform team use an Argo CD ApplicationSet with a Helm generator instead of defining separate Argo CD Applications for each cluster environment manually?

- To completely replace Helm and render raw Kubernetes manifests without using charts
- To dynamically create multiple Argo CD Applications from a single Helm chart using different values per environment
- To allow Argo CD to install and manage the Helm CLI on all developer laptops
- To ensure that Helm charts can only be deployed to a single cluster at a time



Question 40:

In Kubernetes, which API resource is specifically designed to control ingress and egress traffic to and from pods at the network layer?

- Service
- Ingress
- NetworkPolicy
- PodDisruptionBudget

question 41:

What Kubernetes object type is designed to enforce a memory ceiling for the aggregate usage of Pods in a namespace?

- Resource Quota
- HorizontalPodAutoscaler
- LimitRange
- Namespace



Question 42:

What is the role of the HTTPRoute GatewayAPI Resource?

- Defining rules for routing HTTP requests to backend services based on host, path, or headers
- Providing the network infrastructure and listener configuration for accepting incoming traffic
- Defining a reusable class of Gateways that share the same configuration and behavior
- Granting permissions for resources to reference services and secrets across namespaces



Question 43:

In a Kubernetes namespace where no LimitRange objects exist, you apply a Pod manifest that explicitly sets resources.limits for each container. What will be the outcome?

- The Pod is rejected because a LimitRange is required to define any container limits
- The Pod is created and uses the explicitly specified limits without any defaulting from LimitRange
- The Pod is created but Kubernetes silently ignores the container limits because no LimitRange exists
- The Pod is created and Kubernetes automatically creates a LimitRange in the namespace to store the limits


Question 44:

What is the primary characteristic of the Baseline Pod Security Standard in Kubernetes?

- The most stringent policy that disallows privilege escalation and enforces non-root operation
- A lenient policy that allows all capabilities but isolates host namespaces
- The most relaxed policy that enables unrestricted privileges and host access
- An intermediate approach that mitigates known privilege escalations while facilitating typical workloads


question 45:

Which of the following is NOT something you can do with Kubernetes Pods?

- Attach an empty Dir volume to a Pod for scratch storage
- Run multiple containers in a single Pod that share the same IP address and volumes
- Create and manage pods via Deployments/StatefulSets and DaemonSets
- Scale a Pod by setting a replicas count on the Pod specification


Question 46:

Kubernetes Security Profiles, such as PodSecurity Policies (PSP) and Kyverno, are essential for enforcing security standards in a Kubernetes environment. Which of the following best describes the primary function of these Kubernetes Security Profiles?

- Orchestrating container deployment and scaling at the cluster level
- Defining and enforcing security settings at the pod level
- Managing node-level security configurations
- Automating the deployment and management of network policies


Question 47:

Which of the following groupings exclusively consists of valid Kubernetes container restart policies?

- Always, OnFailure, Never
- Occasionally, Regularly, Always
- Once, Repeatedly, Never
- Frequently, Sometimes, Always


Question 48:

For a Kubernetes cluster hosting independent HTTP services needing centralized access, path-specific routing, and shared TLS termination, which resource manages these requirements?

- ClusterIP Service
- Ingress
- NodePort Service
- Service Mesh (e.g., Istio)


question 49:

What is a primary reason to use a DaemonSet in Kubernetes rather than a Deployment?

- To create multiple replicas of a pod that can be scaled dynamically
- To assign unique persistent volumes to each pod instance
- To ensure that a pod is running on every node for infrastructure-level tasks
- To automatically restart failed pods and manage service discovery



question 50:

To securely store a TLS certificate and private key as a Kubernetes secret of type 'tis', which kubectl command should be used?

- kubectl create secret tls my-tls --cert=server.crt --key=server.key
- kubectl create tls-secret my-tls --certificate=server.crt --private-key=server.key
- kubectl create secret generic my-tls --tls-cert=server.crt --tis-key=server.key
- kubectl create secret tls my-tls --file=server.crt --file=server.key



Question 51:

During voluntary Kubernetes node maintenance, which Pod Disruption Budget field is the best design choice to ensure 60% of Pods remain available when the deployment has 10 replicas?

- maxUnavailable: 41%
- minAvailable: 60%
- requiredPods: 6
- availabilityThreshold: 60


question 52:

What is the primary function of the kubectl top command in Kubernetes?

- To display the resource usage of nodes and pods in the cluster
- To show the top-level Kubernetes objects in a namespace
- To rank pods based on their resource allocation
- To display the highest priority pods in a cluster


Question 53:

In Kubernetes, which API maturity level is usually regarded as "safe enough" for general use, but still not fully guaranteed against breaking changes?

- Alpha
- Beta
- General Availability (GA)
- Deprecated


Question 54:

Which kubectl command is used to list all the API resources, such as Pods, Services, and Deployments, available in a Kubernetes cluster?

- kubectl get all
- kubectl api-resources
- kubectl describe resources
- kubectl list-apis

Question 55:

Which Kubernetes distribution, known for its minimal resource requirements and ease of installation, is particularly well-suited for lot and edge computing environments?

- OpenShift
- Docker Swarm
- k3s
- EKS

Question 56:

In the field of IT operations and software development, SRE stands for a discipline that emphasizes automation, continuous improvement, and a balanced approach to system reliability and features.

What does SRE stand for?

- Systematic Review Engineering
- Software Runtime Environment
- Site Reliability Engineering
- Service Resource Engineering

question 57:

Within a Helm chart structure, which file holds the default configuration settings that users can be customized during a helm upgrade operation?

- templates/service.yaml
- values.yaml
- Chart.yaml
- requirements.yaml


question 58:

In a Kubernetes cluster, how are namespaces and labels primarily intended to be used when organizing and operating workloads?

- Namespaces are used to logically isolate resources within a cluster, while labels are key/value metadata used to group and select resources
- Namespaces are used to ensure pods from different deployments always run on different nodes, while labels are used only for grouping objects
- Namespaces are used exclusively for security isolation, while labels are used only to configure preferences
- Namespaces are reserved for system components, while labels are identifiers


Oral question 59:

In a multi-cluster Kubernetes environment requiring centralized network policy enforcement, which API enables platform teams to manage infrastructure bindings while allowing developers to declare routing rules (e.g., 'route api.example.com to backend-service')?

NetworkPolicy
Gateway API
EndpointSlice
ClusterClass


question 60:

In a Kubernetes cluster, what does load balancing primarily refer to?

- Distributing incoming network traffic across multiple healthy Pods backing a Service
- Restarting failed Pods on a node to balance load
- Persisting application data across node restarts
- Distributing user access to the Kubernetes API


Question 61:

What is the primary function of the Kubelet in a Kubernetes cluster?

- It schedules pods to run on nodes
- It manages the lifecycle of containers on a node
- It exposes APIs for cluster management
- It balances network traffic among pods

question 62:

When Kubernetes pods repeatedly fail with CrashLoopBackOff errors during a database migration, which diagnostic approach most efficiently isolates the root cause?

- Increase pod resource limits in the deployment manifest and redeploy
- Check kubelet service status on affected nodes using systemctl
- Review container environment variables using kubectl get configmap
- Analyze container exit codes and restart policies via kubectl describe pod



Oral question 63:

In Kubernetes RBAC, how do Role and ClusterRole differ when you are granting permissions to namespaced resources such as Pods or Secrets?

- A Role and a ClusterRole are identical for namespaced resources; only their names differ
- A Role is scoped to a single namespace, while a ClusterRole is cluster-scoped and can be reused across multiple namespaces via RoleBindings
- A Role can only reference cluster-scoped resources, while a ClusterRole can only reference namespaced resources
- A Role is for users and a ClusterRole is for service accounts

Question 64:

In service meshes, which project is commonly used to handle both incoming and outgoing traffic?

- HAProxy
- NGINX
- Traffic
- Envoy Proxy



