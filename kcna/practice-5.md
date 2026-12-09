Question 1:

In Kubernetes, which feature is effective for managing costs by allowing for the categorisation and organisation of resources?

- Namespaces
- Annotations
- Labels
- Taints and Tolerations



Question 2:

Which open-source storage platform offers integrated block, file, and object storage, making it a versatile choice for distributed environments?

- MinIO
- Ceph
- HDFS
- Swift


Question 3:

In Kubernetes, which object is most suitable for deploying stateless applications?

StatefulSet
PersistentVolume
Deployment
Service


Question 4:

Which open-source cloud-native orchestrator can be used to automate the deployment and management of Ceph?

Kubernetes
Ansible
Terraform
Rook


mouth

Question 5:

In the realm of Kubernetes, which tool is specifically designed for orchestrating and managing complex parallel workflows and batch jobs?

Kubernetes Jobs
Helm
Prometheus
Argo Workflows

Question 6:

In Kubernetes, what is the primary resource that bundles containers with shared storage and network settings to form a single deployable instance?

A ReplicaSet ensuring pod replication and availability
A ConfigMap storing configuration data for applications
A PersistentVolume providing durable storage to pods
A Pod managing one or more containers with common resources



Question 7:

In Kubernetes, which feature is crucial for managing distributed stateful applications to avoid conflicts like "split-brain" scenarios?

Pod Disruption Budgets
Horizontal Pod Autoscaler
Leader Election
StatefulSets


Question 8:

In Kubernetes, how are the container specifications in Deployments and StatefulSets similar?

- Both require different container specifications for each replica
- Both use a unique container spec for stateful and stateless applications
- Both Deployments and StatefulSets use the same container spec within their pod templates
- The container spec varies significantly between Deployments and StatefulSets


Question 9:

What is a Dockerfile in the context of containerization?

A configuration file that automates the deployment of multiple containers
A script used to create Docker volumes for persistent storage
A text document containing all the commands to build a Docker image
A runtime environment specification for Docker containers



Question 10:

A platform team lead is evaluating events for her team's professional development. How do Kubernetes Community Days (KCDs) typically differ from large commercial Kubernetes conferences?

KCDs are community-driven events focused in a specific region or city
KCDs are invite-only events for users using CNCF projects
KCDs are sponsored events with vendor keynotes and product overviews
KCDs are virtual events that anyone can attend



Question 11:

Which function is primarily associated with Kubernetes Security Contexts?

Isolating pods from each other
Configuring container resource constraints
Implementing node level security measures
Defining container or pod level security settings



Question 12:

Who is responsible for the governance and operation of hosted projects under the Cloud Native Computing Foundation (CNCF)?

The individual project maintainers
The Linux Foundation
The CNCF Technical Oversight Committee
The Open Source Initiative


Question 13:

Which open standard provides a specification for container images and runtimes, ensuring consistency and compatibility in the container ecosystem?

Docker
Kubernetes
Open Container Initiative (OCI)
Cloud Native Computing Foundation (CNCF)


Question 14:

What does CNCF stand for in the context of cloud-native computing?

Cloud Native Computing Foundation
Comprehensive Network Computing Framework
Containerized Network Configuration Facility
Cloud Network Coordination Federation

Question 15:

What is the recommended approach for setting up continuous deployment of multiple applications using Argo CD?

- Creating a separate Application resource for each application and managing them individually.
- Defining an ApplicationSet that uses a generator to target multiple applications from a single configuration.
- Using a custom script to update Application resources whenever changes occur in the source repository.
- Deploying applications using Helm charts with the 'helm upgrade' command in a Cl pipeline.



Question 16:

In Kubernetes, which tool is specifically designed as a comprehensive service mesh to control, secure, and observe the interactions between microservices, apart from facilitating advanced traffic management?

Traefik
MetalLB
istio
Weave Net


Question 17:

In a GitOps-based Kubernetes environment, which action contradicts the methodology's core principles?

- Manually applying cluster changes using kubectl commands
- Storing all Kubernetes manifests in a version-controlled Git repository
- Automatically synchronizing deployments with updates from the Git repo
- Implementing declarative configuration for infrastructure as code


Question 18:

In Prometheus, which metric type represents a value that can arbitrarily go up or down, like temperature or memory usage?

Counter
Histogram
Gauge
Summary



Question 19:

Which product is built using the GitOps Toolkit, a set of composable APIs and specialised tools for building GitOps-based continuous delivery systems?

Argo CD
Jenkins X
Flux
Spinnaker


Oral question 20:

Which tool is typically used in combination with Prometheus to visualise and analyse data?

Jenkins
Grafana
Docker
Kubernetes Dashboard


Question 21:

Which Kubernetes resource defines the unit of work that the scheduler assigns to a node and consists of one or more tightly coupled containers?

Deployment
ReplicaSet
Pod
StatefulSet



Oral question 22:

Which of the following describes the Kubernetes ClusterIP service?

- Exposes an application on a static port across all nodes using their individual IP addresses
- Automatically provisions an external load balancer to direct traffic to backend pods
- Maps a service to an external DNS name for resolution outside the Kubernetes network
- Provides an internal virtual IP address only reachable by workloads within the Kubernetes environment



Oral question 23:

In a Kubernetes cluster, which kubectl command is used to mark a node as unschedulable so that no new Pods are scheduled onto it while leaving existing Pods running?

kubectl drain node-1 --ignore-daemonsets --delete-emptydir-data
kubectl cordon node-1
kubectl taint nodes node-1 key=value:NoSchedule
kubectl uncordon node-1



Question 24:

A developer has configured a Kubernetes Service to route traffic to their application. The service makes use of Kubernetes EndpointSlices that contain IP addresses pointing to the which type of Kubernetes Object?

Pod
Node
Deployment
Container


Oral question 25:

When decommissioning a Kubernetes node during a security incident, which method ensures minimal application disruption by gracefully terminating pods and enforcing budget constraints?

Apply a NoExecute taint to the node and wait for automatic pod eviction
Use kubectl rollout restart for all affected StatefulSets
Force-delete the node using kubectl delete --grace-period=0
Perform a controlled drain with kubectl drain and PDB checks


Question 26:

What are the primary modes of service discovery within a Kubernetes cluster?

Load Balancers and Ingress Controllers
Environment Variables and DNS
ConfigMaps and Secrets
Volumes and PersistentVolume Claims



Oral question 27:

When using kubectl logs, which command-line flag is used to specify a particular container inside a pod?

- --namespace or -n
- --stdin or -i
- --container or -c
- --selector or -l

Oral question 28:

When categorizing cloud-native tools for microservices architectures, Istio is primarily identified as which type of technology?

- Persistent Storage
- Container Orchestration
- CI/CD
- Service Mesh



Question 29:

For troubleshooting a Kubernetes application, which kubectl exec command accurately lists all environment variables in a specific container of a running pod?

- kubectl exec <pod> -c <container> -- env
- kubectl exec <pod> --env -c <container>
- kubectl exec <pod> -- /bin/sh -c 'printenv'
- kubectl exec <pod> -- cat /proc/self/environ


Question 30:

What are the four pillars of Cloud Native Architecture?

- Microservices, Containers, DevOps, CI/CD
- Virtual Machines, Containers, DevOps, CI/CD
- Microservices, Serverless, Agile, Containers
- Containers, DevOps, Big Data, Serverless



Question 31:

You run the command kubectl get pods -I app-web in a Kubernetes cluster. What does this command illustrate about the relationship between labels and selectors?

The command creates a new label app=web on all existing pods
The -I flag applies a label selector that filters pods based on their labels
The -I flag edits pod labels so that all pods match app=web
The command shows that labels can only be used with pods and not with other resource types



Question 32:

A company's security policy requires real-time vulnerability scanning on every physical and virtual machine in their hybrid cloud environment. Which Kubernetes resource ensures an identical security agent pod runs automatically on each cluster node, including new nodes added during auto-scaling events?

- DaemonSet
- StatefulSet
- Deployment
- ReplicaSet

Question 33:

Which component in Kubernetes automatically adjusts the number of nodes in a cluster based on the demands of the workloads?

- Horizontal Pod Autoscaler
- Vertical Pod Autoscaler
- Cluster Autoscaler
- Pod Disruption Budget


Question 34:

Which of the following is a primary security benefit of maintaining a Software Bill of Materials (SBOM)?

- It provides visibility into third-party components and their vulnerabilities.
- It reduces the cost of software licensing.
- It improves the performance of the application.
- It ensures compliance with data residency requirements.

Question 35:

In a standard Kubernetes cluster, which types of objects are directly targeted by a HorizontalPodAutoscaler (HPA) to adjust the number of running Pods?

- Individual Pods
- Deployments, ReplicaSets and StatefulSets
- ConfigMaps and Secrets
- Nodes in the cluster


Question 36:

In Kubernetes, how are resources like Pods and Services represented when being accessed or modified through the API server?

- Text Objects
- JSON Objects
- YAML Objects
- REST Objects

Question 37:

For a scalable web application in Kubernetes that requires zero-downtime updates and automatic rollback capabilities, which controller is most appropriate?

- Job
- CronJob
- ReplicaSet
- Deployment

Question 38:

In a Kubernetes cluster, what is the primary role of etcd?

- To balance load across multiple nodes
- To store configuration and state data for the cluster
- To manage network policies for pods
- To schedule and run containers on nodes

Question 39:

What option aligns to the 'traditional' workflow of a CI/CD pipeline, where "D" in CI/CD stands for Deployment?

- Build, Testing, Release, Delivery
- Testing, Build, Release, Deployment
- Build, Testing, Security, Deployment
- Build, Testing, Release, Deployment

Question 40:

What is the upper limit for total pods in a Kubernetes cluster?

120,000
180,000
150,000
220,000

mouth

Question 41:

To enforce uniform security policies across all worker nodes in a Kubernetes infrastructure, which controller guarantees that a dedicated pod is instantiated automatically on each node, even when the cluster scales horizontally?

DaemonSet
Job
Deployment
StatefulSet

Oral question 42:

What is the maximum number of nodes supported in a Kubernetes cluster?

2,000
5,000
8,000
12,000

Oral question 43:

On a Kubernetes worker node, which component ensures that containers within a Pod are running as specified?

kubelet
kube-controller-manager
kube proxy
container runtime



Question 44:

In Kubernetes, Pod Disruption Budgets (PDBs) were introduced to protect against voluntary disruptions. What is their primary function?

Allocating persistent storage to pods
Balancing load across different pods during high traffic
Maintaining a minimum number of available replicas during voluntary disruptions
Providing a mechanism for autoscaling pods based on resource usage



Question 45:

To set a namespace-level alert for Pods that deviate from the Pod Security Standards' baseline requirements, which kubectl command should be used?

kubectl label --overwrite ns example pod-security.kubernetes.io/enforce=baseline
kubectl annotate --overwrite ns example pod-security.kubernetes.io/warn=baseline
kubectl label --overwrite ns example pod-security.kubernetes.io/audit=baseline
kubectl label --overwrite ns example pod-security.kubernetes.io/warn=baseline


Question 46:

When a Kubernetes Pod remains in a non-ready state (0/1) despite running containers, which specific controller mechanism prevents it from receiving traffic?

Readiness Probe
Pod Disruption Budget
Topology Spread Constraints
StorageClass Commissions



Question 47:

What is the recommended Kubernetes configuration to universally enforce non-privileged pod execution across every namespace?

- Install a Network Policy in each namespace that blocks all incoming and outgoing traffic
- Activate the Pod Security Admission controller and apply the label 'pod-security.kubernetes.io/enforce: restricted' to every namespace
- Implement a ClusterRoleBinding granting the cluster-admin ClusterRole to the system:serviceaccounts group
- Set up a PodSecurity Policy that forbids privileged containers and configure it as the default for all namespaces


Question 48:

Which of the following are valid restart policies for containers in Kubernetes?

- Always, Never, Sometimes
- Always, Never, OnFailure
- Sometimes, Occasionally, OnFailure
- OnDemand, Always, Never


Question 49:

What is the approach cert-manager employs to enable applications in a Kubernetes cluster to automate TLS certificates?

- Storing certificates in Config Maps that applications access through volume mounts
- Injecting certificates directly into application pods using sidecar containers
- Exposing certificates via a custom API endpoint for dynamic retrieval by applications
- By generating and maintaining Kubernetes Secrets with certificates that other resources reference



Question 50:

In Kubernetes, what is the smallest unit of compute that you can define and manage?

- Cluster
- Node
- Pod
- Service


Question 51:

Which statement best describes a core difference between a Kubernetes Config Map and a Secret?

- Both ConfigMaps and Secrets are intended only for storing sensitive data like passwords and API keys
- A Config Map is intended for non-sensitive configuration data, while a Secret is intended for sensitive values that should be handled more securely by the cluster
- A Secret can only be mounted as a volume, while a Config Map can only be exposed as environment variables
- A ConfigMap is always encrypted at rest by default, while a Secret is always stored in plain text



Question 52:

What is the primary purpose of an Init Container in Kubernetes?

To provide additional security measures for the main application container
To initialise environment variables for the main application container
To execute pre-start tasks or setup actions before the main application container starts
To manage log files generated by the main application container


Question 53:

Which of the following is a valid example of semantic versioning?

- 1.2.3
- 1.2
- Version One
- 1.2-beta


Oral question 54:

In Kubernetes, which field within a Deployment's specification is used to define the Pod template that will be used to create Pods?

- spec.containers
- spec.replicas
- spec.template
- spec.selector

Oral question 55:

Within Kubernetes pod configuration, what is the principal purpose of utilizing a ConfigMap?

- Delivering non-confidential configuration data to containers via environment variables or volume mounts
- Managing sensitive credentials like API keys and database passwords
- Defining the command and arguments executed when the container starts
- Allocating persistent storage volumes for data preservation

Oral question 56:
In a default Kubernetes cluster with CoreDNS enabled, how are Service resources exposed through the internal DNS, and how do namespaces influence the DNS names that pods use to reach a Service?

- Each Service automatically gets a DNS record pointing directly to all node IPs, using the pattern service-name.node.cluster.local, and namespaces are ignored
- Services are not integrated with Kubernetes DNS, so pods must use Service IP addresses or environment variables instead of DNS names
- Kubernetes automatically creates DNS records that map names like service-name.namespace.svc.cluster.local to the Service's virtual IP, and pods can use shorter names like service-name for Services in the same namespace
- Each pod registers its own DNS name and Services just query DNS to discover pod IPs, so there is no DNS record for the Service itself



Oral question 57:

Which Kubernetes component is responsible for translating service names to IP addresses within the cluster network?

- CoreDNS
- kube proxy
- Ingress Controller
- Container Network Interface (CNI) plugin


Question 58:

What tool is commonly used for installing and managing applications in a Kubernetes cluster?

Docker Compose
Helm
Kubernetes Dashboard
kubectl



Question 59:

What is the primary function of the Gateway API within Kubernetes clusters?

- To automate scaling decisions for workloads based on network metrics
- To encrypt network traffic between pods using mutual TLS authentication
- To manage internal DNS resolution for service discovery across namespaces
- To provide a framework for controlling request routing to Kubernetes services


Oral question 60:
What does the node Selector field in a PodSpec use to place Pods on specific nodes in a Kubernetes cluster?

The CPU and memory capacity of nodes
Labels assigned to nodes
The health status of nodes
The geographic location of nodes


Question 61:

Which Kubernetes resource management mechanism specifically restricts the cumulative memory consumption across all workloads within a designated namespace?

ResourceQuota
PriorityClass
NetworkPolicy
HorizontalPodAutoscaler


Question 62:

In Kubernetes, what is the primary function of a CNI (Container Network Interface) plugin?

- Allow containers inside the same Pod to share a localhost network
- Enable Pods on separate nodes to communicate with each other
- Provide secure communication between the kubelet and the API server
- Handle traffic routing only for Pods scheduled on the same node



Question 63:

How do Roles and ClusterRoles differ in scope within Kubernetes RBAC?

- Roles are limited to a specific namespace, while ClusterRoles have cluster-wide applicability
- Roles can only control cluster-scoped resources, but ClusterRoles manage all resource types across namespaces
- A Role is bound exclusively to ServiceAccounts, whereas a ClusterRole can be bound to any subject
- ClusterRoles inherently cover every namespace by default, whereas Roles need binding to each namespace individually


Oral question 64:
In the context of cloud-native applications, which framework is recognised as the standardised interface specification for service meshes?

ServiceMeshInterface (SMI)
ServiceMeshArchitecture (SMA)
ServiceMesh Protocol (SMP)
ServiceMeshFramework (SMF)
