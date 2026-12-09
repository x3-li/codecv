## Question 1

Within Kubernetes architecture, which component continuously ensures that deployed applications adhere to their specified configurations?

- A. etcd
- B. Controller Manager
- C. Scheduler
- D. kubelet

## Question 2 (Oral)

Which Linux feature is utilised by Kubernetes for container isolation, limits the resource usage of a process or a set of processes?

- A. SELinux
- B. iptables
- C. cgroups
- D. namespaces

## Question 3

When troubleshooting update failures for a Deployment called 'api-service', which command reveals all historical versions and their change triggers?

- A. kubectl rollout history deployment/api-service
- B. kubectl get events --field-selector involvedObject.kind=Deployment
- C. kubectl describe deployment api-service --show-revisions
- D. kubectl version deployment/api-service --details

## Question 4

To optimize resource utilization during a cloud migration, your team is debating containerization versus virtualization. Which characteristic uniquely enables containers to achieve higher density per host compared to virtual machines?

- A. Containers leverage hardware-assisted virtualization extensions for direct CPU access, reducing emulation overhead
- B. Each container bundles its own kernel dependencies, allowing finer-grained resource throttling than virtual machines
- C. Containers share the host OS kernel, eliminating redundant operating system processes across workloads
- D. Virtual machines require container runtime engines that add abstraction layers consuming additional memory

## Question 5 (Oral)

What is the purpose of the Rolling Update strategy in a Kubernetes Deployment?

- A. To update all pods simultaneously to a new version
- B. To incrementally update pods with a new version while maintaining availability
- C. To roll back deployments to a previous stable version
- D. To balance load across different pods during high traffic

## Question 6 (Oral)

In terms of security best practices for containerization, why is it considered a bad practice to omit the USER directive in a Dockerfile?

- A. It causes the container to run with default network settings
- B. It leads to inefficient use of container storage
- C. The container will run as root which poses a security risk
- D. It prevents the container from being scaled properly

## Question 7

Which of the following best describes the concept of vertical scaling of an application?

- A. Increasing the number of instances of an application
- B. Adding more nodes to a Kubernetes cluster
- C. Increasing the computational resources (like CPU or memory) of an existing instance
- D. Distributing an application's load across multiple geographic locations

## Question 8 (Oral)

Which of the following container runtimes are recognized for providing enhanced security features, such as stronger isolation through virtualization?

- A. Docker and containerd
- B. rkt and LXC
- C. Kata Containers and gVisor
- D. CRI-O and Docker Swarm

## Question 9

In a Kubernetes node, which component is primarily responsible for ensuring that the containers are running as defined in the Pod specifications?

- A. API Server
- B. Container Runtime
- C. Kubelet
- D. Scheduler

## Question 10

In Kubernetes, what does Service Discovery refer to?

- A. A process for automatically scaling applications based on demand
- B. A system that allows services to locate and communicate with each other on the network
- C. A tool for managing persistent storage for services
- D. A strategy for distributing network traffic evenly among services

## Question 11

When a Pod is created in Kubernetes without specifying a Service Account, which default Service Account is used?

- A. root
- B. kube-admin
- C. default
- D. system

## Question 12

Which Kubernetes component is responsible for exposing applications running on a set of Pods as a network service?

- A. Deployment
- B. Service
- C. Ingress
- D. ConfigMap

## Question 13

When a pod-based application requires secure Kubernetes API access independent of user credentials, which method aligns with cluster security best practices?

- A. Embed a static API token in a ConfigMap for the application to use.
- B. Mount a pre-configured kubeconfig file with limited permissions as a volume.
- C. Associate a custom ServiceAccount with the pod and bind it to a least-privilege Role.
- D. Modify the default service account's RBAC policies to grant broader access.

## Question 14

In Kubernetes, what modification is made to a ClusterIP service to create a headless service?

- A. Setting the ClusterIP to 'None'
- B. Changing the service type to NodePort
- C. Enabling session affinity
- D. Assigning an external IP address

## Question 15

What is the main function of OpenID Connect (OIDC) when integrated with Kubernetes?

- A. To handle encryption of secrets within etcd
- B. To determine which nodes should run specific pods
- C. To authenticate cluster users using an external identity provider
- D. To configure container runtime environments

## Question 16

When the kubectl expose command is used in Kubernetes, which component is created?

- A. Deployment
- B. Service
- C. Pod
- D. ReplicaSet

## Question 17

In Kubernetes architecture, which component is considered the "source of truth" for all cluster state and configuration?

- A. API Server
- B. etcd
- C. Kubelet
- D. Scheduler

## Question 18

In the CI/CD pipeline, what does "Integration" in Continuous Integration (CI) particularly emphasise?

- A. The combination and testing of code changes from multiple developers to a shared repository
- B. The connection of various stages of the pipeline for seamless software delivery
- C. Integration of automated deployment tools into the software development process
- D. Merging different application features into a final product for release

## Question 19

What is the default setting for the --authorization-mode flag in the Kubernetes API server if the --authorization-config is not used?

- A. AlwaysAllow
- B. AlwaysDeny
- C. RBAC
- D. Node

## Question 20

What is the essential requirement for a successful canary deployment in Kubernetes?

- A. Gradual shifting of user traffic to the new version while monitoring key metrics
- B. Full cluster restart after deployment to ensure consistency
- C. Deployment of the new version to all nodes in parallel
- D. Use of multiple ingress controllers for A/B testing

## Question 21 (Oral)

When establishing a highly available Kubernetes control plane, which etcd configuration step is most vital during initial deployment to prevent split-brain scenarios?

- A. Deploying all etcd members within a single availability zone for low latency
- B. Configuring an odd number of etcd nodes, minimally three, for quorum resilience
- C. Enabling daily automated backups to cloud storage
- D. Isolating etcd traffic on a dedicated high-bandwidth network

## Question 22

What is the default update strategy used by Kubernetes Deployments for rolling out updates?

- A. Recreate
- B. RollingUpdate
- C. Blue/Green Deployment
- D. Canary Deployment

## Question 23 (Oral)

Which Kubernetes feature automatically scales the number of pods in a deployment or replica set based on observed CPU utilisation or other select metrics?

- A. Kubernetes Service
- B. Horizontal Pod Autoscaler
- C. Deployment Controller
- D. StatefulSets

## Question 24 (Oral)

When you need to manage and provide persistent data for an application running in Kubernetes, which resource should you use?

- A. ConfigMap
- B. Secret
- C. Persistent Volume
- D. Service Account

## Question 25

What are the three pillars of observability in a software system?

- A. Logs, Metrics, Traces
- B. Performance, Reliability, Scalability
- C. Configuration, Optimization, Automation
- D. Security, Compliance, Governance

## Question 26 (Oral)

In Kubernetes, what could be a use case for combining Init Containers with Persistent Volume Claims (PVCs)?

- A. To perform real-time data processing in stateful applications
- B. To initialise a database schema before the application starts
- C. To provide dynamic scaling for stateless applications
- D. To manage network policies for inter-pod communication

## Question 27 (Oral)

In Kubernetes, what is a primary benefit of DaemonSets when deploying system-level pods like monitoring agents?

- A. Balances pod replicas evenly across nodes for optimal resource utilization
- B. Guarantees that every node runs a single pod instance and adapts to cluster scaling
- C. Automatically rolls back pod updates upon failure detection
- D. Restricts resources per pod to prevent node overutilization

## Question 28

Which of the following situations would be most appropriately handled by a StatefulSet in Kubernetes?

- A. An application that runs as a stateless service and scales horizontally without the need for persistent data
- B. A service that must run on every node in the cluster, such as a logging agent
- C. A workload needing durable storage and consistent network identifiers for each instance
- D. A task that needs to run a single time to process a batch of data and then terminate

## Question 29

What is the primary purpose of the kubectl explain command in Kubernetes?

- A. To display detailed information about a specific pod or deployment
- B. To retrieve logs from containers within a pod
- C. To show documentation and field definitions for Kubernetes resources
- D. To execute commands within a container in a pod

## Question 30

The cloud-native architecture centered around microservices proves to be a strong system that ensures what key quality in software systems?

- A. High performance
- B. Resiliency
- C. Rapid development
- D. Simplified management

## Question 31

When you need to examine the environment variables within an active container in a Kubernetes pod, which kubectl exec command should be employed?

- A. kubectl exec -it <pod> env
- B. kubectl exec <pod> env
- C. kubectl exec <pod> --env
- D. kubectl exec <pod> -- printenv

## Question 32

Which statement best describes Envoy in a cloud-native microservices architecture?

- A. A CNCF graduated project that acts as a dedicated high-speed proxy, widely used as the data plane in service mesh architectures like Istio
- B. A CNCF incubating project that provides a centralized API gateway for exposing microservices to external clients
- C. A Kubernetes-native controller responsible for scheduling pods across nodes and managing service discovery
- D. A distributed tracing backend that aggregates spans and provides a UI for visualizing microservice call graphs

## Question 33

A developer runs the command 'kubectl logs -f my-pod' to view logs from a running pod. What is the effect of the '-f' option in this command?

- A. It displays the logs from the previous instance of the container (if the container has restarted)
- B. It aggregates and displays logs from all pods that have the same labels as the pod 'my-pod'
- C. It streams the log output continuously until the user interrupts the command
- D. It specifies the container within the pod named 'my-pod' to retrieve logs from

## Question 34

A cloud native advocate is observed hosting workshops to demonstrate CNCF project usage, presenting at industry events to advocate for cloud native technologies, and guiding newcomers through their first contributions to the community. Based on these activities, which CNCF role is this individual most likely fulfilling?

- A. Technical Oversight Committee (TOC)
- B. Project Maintainers
- C. Special Interest Group (SIG)
- D. CNCF Ambassador

## Question 35

Which Argo CD configuration element enables continuous deployment when using ApplicationSets?

- A. A Kubernetes CronJob that periodically runs kubectl apply commands
- B. Direct modification of Deployment resources in cluster memory
- C. Git repository references in the ApplicationSet spec triggering automatic syncs
- D. A custom operator watching ConfigMap changes for deployment updates

## Question 36

Which organization oversees the development and standardization of cloud-native technologies including Kubernetes?

- A. Cloud Native Computing Foundation
- B. Container Network Coordination Forum
- C. Centralized Network Configuration Federation
- D. Cluster Node Compliance Foundation

## Question 37

In an Argo CD environment, which setup allows a new appliction to be consistently deployed across all managed clusters without manual intervention?

- A. Define an Argo CD Project with cluster-scoped permissions and auto-sync enabled
- B. Set up a SyncPolicy with automated triggers on the cluster-secret resource
- C. Implement a single Application resource using a wildcard destination for all clusters
- D. Configure an ApplicationSet resource linked to a Git repository storing the microservice's Kubernetes definitions

## Question 38

Which Kubernetes feature allows you to filter and retrieve a specific set of resources that share defined labels?

- A. Annotations
- B. Resource Limits
- C. Label Selectors
- D. Labels

## Question 39

In Kubernetes, what primary benefit is achieved by implementing Network Policy resources?

- A. Increased storage efficiency for pod data
- B. Enhanced load balancing across services
- C. Controlled and restricted network traffic flows between pods as required
- D. Automated scaling of pod resources based on network usage

## Question 40

You are defining a convention for metadata in your Kubernetes cluster. How should you use annotations compared to labels on Kubernetes objects?

- A. Use annotations for all metadata and avoid labels completely
- B. Use labels for identifying and selecting objects, and annotations for non-identifying metadata consumed by tools
- C. Use annotations only for node affinity and taints, labels for everything else
- D. Use labels strictly for metrics collection and annotations strictly for autoscaling

## Question 41 (Oral)

In Kubernetes, how do Network Policies behave when multiple policies are applied to the same set of pods?

- A. They override each other, with the latest policy taking precedence
- B. They are additive, where each additional policy further restricts allowed traffic
- C. Only the most permissive policy is applied
- D. They cause a conflict and result in an error

## Question 42

A pod in a Kubernetes cluster is stuck in CrashLoopBackOff. The container logs indicate that the application started but then immediately exited with a non-zero exit code. What is the most probable cause?

- A. The application encountered an unhandled exception during startup
- B. The pod's CPU request is set too low, causing the process to be throttled
- C. The container is unable to resolve the hostname of a dependent service due to DNS misconfiguration
- D. The image registry requires authentication which was not provided in the pod specification

## Question 43

To enforce the Baseline security profile for pods in the 'production' namespace using Kubernetes built-in controls, what should a cluster administrator do?

- A. Create a ValidatingWebhookConfiguration that checks for baseline compliance.
- B. Label the namespace to enable the Pod Security Admission controller with the Baseline profile.
- C. Deploy a DaemonSet that runs security scans on each node.
- D. Apply a SecurityContextConstraint to the namespace.

## Question 44 (Oral)

How do Pod Disruption Budgets (PDBs) in Kubernetes help manage voluntary disruptions?

- A. They automatically scale up pods during high load
- B. They ensure a minimum number of pods are always running during voluntary disruptions
- C. They restart disrupted pods on different nodes
- D. They prioritise which pods are disrupted first based on resource usage

## Question 45

Which description best captures the defining features of the Baseline Pod Security Standard in Kubernetes?

- A. The most lenient policy allowing unrestricted privileges and host system access
- B. The strictest policy prohibiting privilege escalation and requiring non-root execution
- C. A balanced approach that blocks known privilege escalations while accommodating common workloads
- D. An unrestricted policy allowing all capabilities while isolating host namespaces

## Question 46

In Kubernetes, what event triggers the kube-scheduler to assign a Pod to a specific node?

- A. When a Pod is deleted from a node
- B. When a new Pod is created and needs to be scheduled
- C. After a Pod completes its execution
- D. When a node is added to the cluster

## Question 47

As part of enhancing security for a Kubernetes-based application, a developer is reviewing how sensitive data from Secrets is prepared for storage in etcd. Which encoding method does Kubernetes apply to this data by default?

- A. Base64
- B. RSA
- C. ETCD-KV
- D. SHA256

## Question 48 (Oral)

You notice that Pods are successfully scheduled onto a specific Kubernetes worker node, but on that node no containers are actually being created or started. Which component on that node is primarily responsible for creating and managing the Pod containers and should be investigated first?

- A. kube scheduler
- B. kube proxy
- C. kubelet
- D. kube apiserver

## Question 49 (Oral)

In Kubernetes, when using Secrets to store sensitive data, how is the data stored within the Secret by default?

- A. Encrypted using a cluster-specific key
- B. Compressed and encrypted using AES-256
- C. Stored unencrypted in base64 encoding
- D. Hashed using SHA-256

## Question 50

What are common components found in a service mesh implementation?

- A. Data plane and Control plane
- B. Pod and Node
- C. Deployment and ReplicaSet
- D. ConfigMap and Secret

## Question 51

In Kubernetes, what is the relationship between Deployments and ReplicaSets?

- A. Deployments are a type of ReplicaSet
- B. ReplicaSets are created and managed by Deployments to ensure the desired number of pod replicas
- C. Deployments and ReplicaSets are completely independent resources with no direct relationship
- D. ReplicaSets are used to manage the storage for Deployments

## Question 52 (Oral)

In Kubernetes, when would you use co-located containers within a single Pod, specifically in a sidecar pattern?

- A. When each container in the Pod requires separate persistent storage
- B. When the sidecar container provides auxiliary support, like logging or monitoring, to the main application container
- C. When containers need to be scaled independently based on their resource usage
- D. When each container in the Pod must communicate with external services separately

## Question 53 (Oral)

Which Kubernetes resource should you use if you need to ensure that an instance of a pod runs on every node in the cluster?

- A. Deployment
- B. DaemonSet
- C. StatefulSet
- D. ReplicaSet

## Question 54 (Oral)

In cloud computing, which approach is best suited for simultaneously managing security threats and optimising costs by identifying unusual activities?

- A. Cloud Cost Reduction
- B. Cloud Anomaly Detection
- C. Cloud Resource Allocation
- D. Cloud Service Efficiency

## Question 55 (Oral)

For managing non-sensitive environment variables in Kubernetes, which resource provides key-value pairs without encryption?

- A. ConfigMap
- B. ServiceAccount
- C. EndpointSlice
- D. HorizontalPodAutoscaler

## Question 56

In a cloud-native environment, which persona is typically responsible for managing Service Level Agreements (SLAs), Service Level Indicators (SLIs), and Service Level Objectives (SLOs)?

- A. DevOps Engineer
- B. Cloud Architect
- C. Site Reliability Engineer (SRE)
- D. System Administrator

## Question 57

In Helm, which command is the standard and recommended way to uninstall a release from a cluster?

- A. helm rollback
- B. helm upgrade
- C. helm history
- D. helm uninstall

## Question 58 (Oral)

In a Kubernetes platform where multiple application teams share the same data-plane, you are planning to move from classic Ingress resources to the Gateway API. Which benefit of Gateway API best addresses separation of concerns and safer multi-tenant traffic management in this scenario?

- A. Using annotations on Ingress resources to configure all load balancer behavior per application team
- B. Relying on a single cluster-wide NetworkPolicy object to isolate traffic between tenants
- C. Introducing role-oriented resources like GatewayClass, Gateway and Route to separate infra ownership from application routing configuration
- D. Replacing Ingress with Service type LoadBalancer for every application namespace

## Question 59

To prevent resource overconsumption in a 'production' namespace, a cluster admin must restrict total CPU usage to 8 cores and memory to 16GiB across all workloads. Which Kubernetes resource enforces these constraints?

- A. HorizontalPodAutoscaler
- B. PodDisruptionBudget
- C. ResourceQuota
- D. ClusterResourceQuota

## Question 60 (Oral)

In Kubernetes, what is the primary responsibility of a CNI plugin?

- A. Allowing communication between containers inside the same Pod
- B. Facilitating Pod-to-Pod networking across different nodes
- C. Enabling API server communication with kubelets
- D. Supporting Pod networking only on a single worker node

## Question 61

In the Kubernetes architecture, what is the primary responsibility of the kubelet running on each worker node?

- A. Schedule Pods onto available nodes based on resource requests and constraints
- B. Maintain the cluster's distributed key-value store for configuration and state
- C. Ensure that containers for Pods assigned to the node are running and healthy according to their PodSpecs
- D. Provide cluster-wide DNS-based service discovery for Services and Pods

## Question 62

In Kubernetes, which entities can utilise the immutable:true attribute to ensure that their data cannot be modified after creation?

- A. Pods and Deployments
- B. ConfigMaps and Secrets
- C. Services and Ingresses
- D. StatefulSets and DaemonSets

## Question 63

During Kubernetes pod initialization, what is the standard execution order for container probes?

- A. Startup first, then Readiness and Liveness concurrently
- B. Liveness first, then Startup, then Readiness
- C. Readiness and Liveness together first, then Startup
- D. All probes execute simultaneously

## Question 64

Which statement best describes the relationship between Kubernetes RBAC and the principle of least privilege?

- A. Kubernetes RBAC replaces the need for least privilege because roles are always secure by default
- B. Kubernetes RBAC is a mechanism that can be configured to enforce least privilege by granting narrowly scoped permissions to users and  ServiceAccounts
- C. Kubernetes RBAC guarantees least privilege as long as you use only ClusterRoles and never namespace-scoped Roles
- D. Kubernetes RBAC is primarily used for pod networking and therefore unrelated to least privilege
