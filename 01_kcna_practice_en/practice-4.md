Question 1:

Within Kubernetes architecture, which component continuously ensures that deployed applications adhere to their specified configurations?

etcd
Controller Manager
Scheduler
kubelet


Oral question 2:

Which Linux feature is utilised by Kubernetes for container isolation, limits the resource usage of a process or a set of processes?

SELinux
iptables
cgroups
namespaces


Question 3:

When troubleshooting update failures for a Deployment called 'api-service', which command reveals all historical versions and their change triggers?

- kubectl rollout history deployment/api-service
- kubectl get events --field-selector involvedObject.kind=Deployment
- kubectl describe deployment api-service --show-revisions
- kubectl version deployment/api-service --details



Question 4:

To optimize resource utilization during a cloud migration, your team is debating containerization versus virtualization. Which characteristic uniquely enables containers to achieve higher density per host compared to virtual machines?

- Containers leverage hardware-assisted virtualization extensions for direct CPU access, reducing emulation overhead
- Each container bundles its own kernel dependencies, allowing finer-grained resource throttling than virtual machines
- Containers share the host OS kernel, eliminating redundant operating system processes across workloads
- Virtual machines require container runtime engines that add abstraction layers consuming additional memory


Oral Question 5:

What is the purpose of the Rolling Update strategy in a Kubernetes Deployment?

- To update all pods simultaneously to a new version
- To incrementally update pods with a new version while maintaining availability
- To roll back deployments to a previous stable version
- To balance load across different pods during high traffic


Oral question 6:

In terms of security best practices for containerization, why is it considered a bad practice to omit the USER directive in a Dockerfile?

- It causes the container to run with default network settings
- It leads to inefficient use of container storage
- The container will run as root which poses a security risk
- It prevents the container from being scaled properly

Question 7:

Which of the following best describes the concept of vertical scaling of an application?

- Increasing the number of instances of an application
- Adding more nodes to a Kubernetes cluster
- Increasing the computational resources (like CPU or memory) of an existing instance
- Distributing an application's load across multiple geographic locations


Oral Question 8:

Which of the following container runtimes are recognized for providing enhanced security features, such as stronger isolation through virtualization?

- Docker and containerd
- rkt and LXC
- Kata Containers and gVisor
- CRI-O and Docker Swarm

Question 9:

In a Kubernetes node, which component is primarily responsible for ensuring that the containers are running as defined in the Pod specifications?

- API Server
- Container Runtime
- Kubelet
- Scheduler

Question 10:

In Kubernetes, what does Service Discovery refer to?

- A process for automatically scaling applications based on demand
- A system that allows services to locate and communicate with each other on the network
- A tool for managing persistent storage for services
- A strategy for distributing network traffic evenly among services


Question 11:

When a Pod is created in Kubernetes without specifying a Service Account, which default Service Account is used?

- root
- kube-admin
- default
- system


Question 12:

Which Kubernetes component is responsible for exposing applications running on a set of Pods as a network service?

- Deployment
- Service
- Ingress
- ConfigMap


Question 13:

When a pod-based application requires secure Kubernetes API access independent of user credentials, which method aligns with cluster security best practices?

- Embed a static API token in a ConfigMap for the application to use.
- Mount a pre-configured kubeconfig file with limited permissions as a volume.
- Associate a custom ServiceAccount with the pod and bind it to a least-privilege Role.
- Modify the default service account's RBAC policies to grant broader access.

Question 14:

In Kubernetes, what modification is made to a ClusterIP service to create a headless service?

- Setting the ClusterIP to 'None'
- Changing the service type to NodePort
- Enabling session affinity
- Assigning an external IP address


Question 15:

What is the main function of OpenID Connect (OIDC) when integrated with Kubernetes?

- To handle encryption of secrets within etcd
- To determine which nodes should run specific pods
- To authenticate cluster users using an external identity provider
- To configure container runtime environments



Question 16:

When the kubectl expose command is used in Kubernetes, which component is created?

- Deployment
- Service
- Pod
- ReplicaSet

Question 17:

In Kubernetes architecture, which component is considered the "source of truth" for all cluster state and configuration?

- API Server
- etcd
- Kubelet
- Scheduler

Question 18:

In the CI/CD pipeline, what does "Integration" in Continuous Integration (CI) particularly emphasise?

- The combination and testing of code changes from multiple developers to a shared repository
- The connection of various stages of the pipeline for seamless software delivery
- Integration of automated deployment tools into the software development process
- Merging different application features into a final product for release

Question 19:

What is the default setting for the --authorization-mode flag in the Kubernetes API server if the --authorization-config is not used?

- AlwaysAllow
- AlwaysDeny
- RBAC
- Node

Question 20:

What is the essential requirement for a successful canary deployment in Kubernetes?

- Gradual shifting of user traffic to the new version while monitoring key metrics
- Full cluster restart after deployment to ensure consistency
- Deployment of the new version to all nodes in parallel
- Use of multiple ingress controllers for A/B testing


Oral question 21:

When establishing a highly available Kubernetes control plane, which etcd configuration step is most vital during initial deployment to prevent split-brain scenarios?

- Deploying all etcd members within a single availability zone for low latency
- Configuring an odd number of etcd nodes, minimally three, for quorum resilience
- Enabling daily automated backups to cloud storage
- Isolating etcd traffic on a dedicated high-bandwidth network


Question 22:

What is the default update strategy used by Kubernetes Deployments for rolling out updates?

- Recreate
- RollingUpdate
- Blue/Green Deployment
- Canary Deployment


Oral question 23:

Which Kubernetes feature automatically scales the number of pods in a deployment or replica set based on observed CPU utilisation or other select metrics?

- Kubernetes Service
- Horizontal Pod Autoscaler
- Deployment Controller
- StatefulSets

Oral question 24:

When you need to manage and provide persistent data for an application running in Kubernetes, which resource should you use?

- ConfigMap
- Secret
- Persistent Volume
- Service Account

Question 25:

What are the three pillars of observability in a software system?

- Logs, Metrics, Traces
- Performance, Reliability, Scalability
- Configuration, Optimization, Automation
- Security, Compliance, Governance

Oral question 26:

In Kubernetes, what could be a use case for combining Init Containers with Persistent Volume Claims (PVCs)?

- To perform real-time data processing in stateful applications
- To initialise a database schema before the application starts
- To provide dynamic scaling for stateless applications
- To manage network policies for inter-pod communication


Oral question 26:
In Kubernetes, what is a primary benefit of DaemonSets when deploying system-level pods like monitoring agents?

- Balances pod replicas evenly across nodes for optimal resource utilization
- Guarantees that every node runs a single pod instance and adapts to cluster scaling
- Automatically rolls back pod updates upon failure detection
- Restricts resources per pod to prevent node overutilization



Question 28:

Which of the following situations would be most appropriately handled by a StatefulSet in Kubernetes?

- An application that runs as a stateless service and scales horizontally without the need for persistent data
- A service that must run on every node in the cluster, such as a logging agent
- A workload needing durable storage and consistent network identifiers for each instance
- A task that needs to run a single time to process a batch of data and then terminate

Question 29:

What is the primary purpose of the kubectl explain command in Kubernetes?

- To display detailed information about a specific pod or deployment
- To retrieve logs from containers within a pod
- To show documentation and field definitions for Kubernetes resources
- To execute commands within a container in a pod



Question 30:

The cloud-native architecture centered around microservices proves to be a strong system that ensures what key quality in software systems?

- High performance
- Resiliency
- Rapid development
- Simplified management

Question 31:

When you need to examine the environment variables within an active container in a Kubernetes pod, which kubectl exec command should be employed?

- kubectl exec -it <pod> env
- kubectl exec <pod> env
- kubectl exec <pod> --env
- kubectl exec <pod> -- printenv

Question 32:

Which statement best describes Envoy in a cloud-native microservices architecture?

- A CNCF graduated project that acts as a dedicated high-speed proxy, widely used as the data plane in service mesh architectures like Istio
- A CNCF incubating project that provides a centralized API gateway for exposing microservices to external clients
- A Kubernetes-native controller responsible for scheduling pods across nodes and managing service discovery
- A distributed tracing backend that aggregates spans and provides a UI for visualizing microservice call graphs


Question 33:

A developer runs the command 'kubectl logs -f my-pod' to view logs from a running pod. What is the effect of the '-f' option in this command?

- It displays the logs from the previous instance of the container (if the container has restarted)
- It aggregates and displays logs from all pods that have the same labels as the pod 'my-pod'
- It streams the log output continuously until the user interrupts the command
- It specifies the container within the pod named 'my-pod' to retrieve logs from



Question 34:

A cloud native advocate is observed hosting workshops to demonstrate CNCF project usage, presenting at industry events to advocate for cloud native technologies, and guiding newcomers through their first contributions to the community. Based on these activities, which CNCF role is this individual most likely fulfilling?

- Technical Oversight Committee (TOC)
- Project Maintainers
- Special Interest Group (SIG)
- CNCF Ambassador

Question 35:

Which Argo CD configuration element enables continuous deployment when using ApplicationSets?

- A Kubernetes CronJob that periodically runs kubectl apply commands
- Direct modification of Deployment resources in cluster memory
- Git repository references in the ApplicationSet spec triggering automatic syncs
- A custom operator watching ConfigMap changes for deployment updates


Question 36:

Which organization oversees the development and standardization of cloud-native technologies including Kubernetes?

- Cloud Native Computing Foundation
- Container Network Coordination Forum
- Centralized Network Configuration Federation
- Cluster Node Compliance Foundation


Question 37:

In an Argo CD environment, which setup allows a new appliction to be consistently deployed across all managed clusters without manual intervention?

- Define an Argo CD Project with cluster-scoped permissions and auto-sync enabled
- Set up a SyncPolicy with automated triggers on the cluster-secret resource
- Implement a single Application resource using a wildcard destination for all clusters
- Configure an ApplicationSet resource linked to a Git repository storing the microservice's Kubernetes definitions

Question 38:

Which Kubernetes feature allows you to filter and retrieve a specific set of resources that share

defined labels?

- Annotations
- Resource Limits
- Label Selectors
- Labels


Question 39:

In Kubernetes, what primary benefit is achieved by implementing Network Policy resources?

- Increased storage efficiency for pod data
- Enhanced load balancing across services
- Controlled and restricted network traffic flows between pods as required
- Automated scaling of pod resources based on network usage



Question 40:

You are defining a convention for metadata in your Kubernetes cluster. How should you use annotations compared to labels on Kubernetes objects?

- Use annotations for all metadata and avoid labels completely
- Use labels for identifying and selecting objects, and annotations for non-identifying metadata consumed by tools
- Use annotations only for node affinity and taints, labels for everything else
- Use labels strictly for metrics collection and annotations strictly for autoscaling


Oral question 41:

In Kubernetes, how do Network Policies behave when multiple policies are applied to the same set of pods?

- They override each other, with the latest policy taking precedence
- They are additive, where each additional policy further restricts allowed traffic
- Only the most permissive policy is applied
- They cause a conflict and result in an error


Question 42:

A pod in a Kubernetes cluster is stuck in CrashLoopBackOff. The container logs indicate that the application started but then immediately exited with a non-zero exit code. What is the most probable cause?

- The application encountered an unhandled exception during startup
- The pod's CPU request is set too low, causing the process to be throttled
- The container is unable to resolve the hostname of a dependent service due to DNS misconfiguration
- The image registry requires authentication which was not provided in the pod specification




Question 43:

To enforce the Baseline security profile for pods in the 'production' namespace using Kubernetes built-in controls, what should a cluster administrator do?

- Create a ValidatingWebhookConfiguration that checks for baseline compliance.
- Label the namespace to enable the Pod Security Admission controller with the Baseline profile.
- Deploy a DaemonSet that runs security scans on each node.
- Apply a SecurityContextConstraint to the namespace.


Oral question 44:

How do Pod Disruption Budgets (PDBs) in Kubernetes help manage voluntary disruptions?

- They automatically scale up pods during high load
- They ensure a minimum number of pods are always running during voluntary disruptions
- They restart disrupted pods on different nodes
- They prioritise which pods are disrupted first based on resource usage


Question 45:

Which description best captures the defining features of the Baseline Pod Security Standard in Kubernetes?

- The most lenient policy allowing unrestricted privileges and host system access
- The strictest policy prohibiting privilege escalation and requiring non-root execution
- A balanced approach that blocks known privilege escalations while accommodating common workloads
- An unrestricted policy allowing all capabilities while isolating host namespaces

Question 46:

In Kubernetes, what event triggers the kube-scheduler to assign a Pod to a specific node?

- When a Pod is deleted from a node
- When a new Pod is created and needs to be scheduled
- After a Pod completes its execution
- When a node is added to the cluster


Question 47:

As part of enhancing security for a Kubernetes-based application, a developer is reviewing how sensitive data from Secrets is prepared for storage in etcd. Which encoding method does Kubernetes apply to this data by default?

- Base64
- RSA
- ETCD-KV
- SHA256

Oral question 48:

You notice that Pods are successfully scheduled onto a specific Kubernetes worker node, but on that node no containers are actually being created or started. Which component on that node is primarily responsible for creating and managing the Pod containers and should be investigated first?

- kube scheduler
- kube proxy
- kubelet
- kube apiserver

Oral question 49:

In Kubernetes, when using Secrets to store sensitive data, how is the data stored within the Secret by default?

- Encrypted using a cluster-specific key
- Compressed and encrypted using AES-256
- Stored unencrypted in base64 encoding
- Hashed using SHA-256


Question 50:

What are common components found in a service mesh implementation?

- Data plane and Control plane
- Pod and Node
- Deployment and ReplicaSet
- ConfigMap and Secret


Question 51:

In Kubernetes, what is the relationship between Deployments and ReplicaSets?

- Deployments are a type of ReplicaSet
- ReplicaSets are created and managed by Deployments to ensure the desired number of pod replicas
- Deployments and ReplicaSets are completely independent resources with no direct relationship
- ReplicaSets are used to manage the storage for Deployments

Oral question 52:

In Kubernetes, when would you use co-located containers within a single Pod, specifically in a sidecar pattern?

- When each container in the Pod requires separate persistent storage
- When the sidecar container provides auxiliary support, like logging or monitoring, to the main application container
- When containers need to be scaled independently based on their resource usage
- When each container in the Pod must communicate with external services separately

Oral question 53:

Which Kubernetes resource should you use if you need to ensure that an instance of a pod runs on every node in the cluster?

- Deployment
- DaemonSet
- StatefulSet
- ReplicaSet

Oral question 54:

In cloud computing, which approach is best suited for simultaneously managing security threats and optimising costs by identifying unusual activities?

- Cloud Cost Reduction
- Cloud Anomaly Detection
- Cloud Resource Allocation
- Cloud Service Efficiency

Oral question 55:

For managing non-sensitive environment variables in Kubernetes, which resource provides key-value pairs without encryption?

- ConfigMap
- ServiceAccount
- EndpointSlice
- HorizontalPodAutoscaler

Question 56:

In a cloud-native environment, which persona is typically responsible for managing Service Level Agreements (SLAs), Service Level Indicators (SLIs), and Service Level Objectives (SLOs)?

- DevOps Engineer
- Cloud Architect
- Site Reliability Engineer (SRE)
- System Administrator

Question 57:

In Helm, which command is the standard and recommended way to uninstall a release from a cluster?

helm rollback
helm upgrade
helm history
helm uninstall


Oral question 58:

In a Kubernetes platform where multiple application teams share the same data-plane, you are planning to move from classic Ingress resources to the Gateway API. Which benefit of Gateway API best addresses separation of concerns and safer multi-tenant traffic management in this scenario?

- Using annotations on Ingress resources to configure all load balancer behavior per application team
- Relying on a single cluster-wide NetworkPolicy object to isolate traffic between tenants
- Introducing role-oriented resources like GatewayClass, Gateway and Route to separate infra ownership from application routing configuration
- Replacing Ingress with Service type LoadBalancer for every application namespace

Question 59:

To prevent resource overconsumption in a 'production' namespace, a cluster admin must restrict total CPU usage to 8 cores and memory to 16GiB across all workloads. Which Kubernetes resource enforces these constraints?

- HorizontalPodAutoscaler
- PodDisruptionBudget
- ResourceQuota
- ClusterResourceQuota

Oral question 60:

In Kubernetes, what is the primary responsibility of a CNI plugin?

- Allowing communication between containers inside the same Pod
- Facilitating Pod-to-Pod networking across different nodes
- Enabling API server communication with kubelets
- Supporting Pod networking only on a single worker node



Question 61:

In the Kubernetes architecture, what is the primary responsibility of the kubelet running on each worker node?

- Schedule Pods onto available nodes based on resource requests and constraints
- Maintain the cluster's distributed key-value store for configuration and state
- Ensure that containers for Pods assigned to the node are running and healthy according to their PodSpecs
- Provide cluster-wide DNS-based service discovery for Services and Pods


Question 62:

In Kubernetes, which entities can utilise the immutable:true attribute to ensure that their data cannot be modified after creation?

- Pods and Deployments
- ConfigMaps and Secrets
- Services and Ingresses
- StatefulSets and DaemonSets

Question 63:

During Kubernetes pod initialization, what is the standard execution order for container probes?

- Startup first, then Readiness and Liveness concurrently
- Liveness first, then Startup, then Readiness
- Readiness and Liveness together first, then Startup
- All probes execute simultaneously


Question 64:

Which statement best describes the relationship between Kubernetes RBAC and the principle of least privilege?

- Kubernetes RBAC replaces the need for least privilege because roles are always secure by default
- Kubernetes RBAC is a mechanism that can be configured to enforce least privilege by granting narrowly scoped permissions to users and  ServiceAccounts
- Kubernetes RBAC guarantees least privilege as long as you use only ClusterRoles and never namespace-scoped Roles
- Kubernetes RBAC is primarily used for pod networking and therefore unrelated to least privilege




