## Question 1

In Kubernetes, which feature is effective for managing costs by allowing for the categorisation and organisation of resources?

- A. Namespaces
- B. Annotations
- C. Labels
- D. Taints and Tolerations

## Question 2

Which open-source storage platform offers integrated block, file, and object storage, making it a versatile choice for distributed environments?

- A. MinIO
- B. Ceph
- C. HDFS
- D. Swift

## Question 3

In Kubernetes, which object is most suitable for deploying stateless applications?

- A. StatefulSet
- B. PersistentVolume
- C. Deployment
- D. Service

## Question 4

Which open-source cloud-native orchestrator can be used to automate the deployment and management of Ceph?

- A. Kubernetes
- B. Ansible
- C. Terraform
- D. Rook

## Question 5 (Oral)

In the realm of Kubernetes, which tool is specifically designed for orchestrating and managing complex parallel workflows and batch jobs?

- A. Kubernetes Jobs
- B. Helm
- C. Prometheus
- D. Argo Workflows

## Question 6

In Kubernetes, what is the primary resource that bundles containers with shared storage and network settings to form a single deployable instance?

- A. A ReplicaSet ensuring pod replication and availability
- B. A ConfigMap storing configuration data for applications
- C. A PersistentVolume providing durable storage to pods
- D. A Pod managing one or more containers with common resources

## Question 7

In Kubernetes, which feature is crucial for managing distributed stateful applications to avoid conflicts like "split-brain" scenarios?

- A. Pod Disruption Budgets
- B. Horizontal Pod Autoscaler
- C. Leader Election
- D. StatefulSets

## Question 8

In Kubernetes, how are the container specifications in Deployments and StatefulSets similar?

- A. Both require different container specifications for each replica
- B. Both use a unique container spec for stateful and stateless applications
- C. Both Deployments and StatefulSets use the same container spec within their pod templates
- D. The container spec varies significantly between Deployments and StatefulSets

## Question 9

What is a Dockerfile in the context of containerization?

- A. A configuration file that automates the deployment of multiple containers
- B. A script used to create Docker volumes for persistent storage
- C. A text document containing all the commands to build a Docker image
- D. A runtime environment specification for Docker containers

## Question 10

A platform team lead is evaluating events for her team's professional development. How do Kubernetes Community Days (KCDs) typically differ from large commercial Kubernetes conferences?

- A. KCDs are community-driven events focused in a specific region or city
- B. KCDs are invite-only events for users using CNCF projects
- C. KCDs are sponsored events with vendor keynotes and product overviews
- D. KCDs are virtual events that anyone can attend

## Question 11

Which function is primarily associated with Kubernetes Security Contexts?

- A. Isolating pods from each other
- B. Configuring container resource constraints
- C. Implementing node level security measures
- D. Defining container or pod level security settings

## Question 12

Who is responsible for the governance and operation of hosted projects under the Cloud Native Computing Foundation (CNCF)?

- A. The individual project maintainers
- B. The Linux Foundation
- C. The CNCF Technical Oversight Committee
- D. The Open Source Initiative

## Question 13

Which open standard provides a specification for container images and runtimes, ensuring consistency and compatibility in the container ecosystem?

- A. Docker
- B. Kubernetes
- C. Open Container Initiative (OCI)
- D. Cloud Native Computing Foundation (CNCF)

## Question 14

What does CNCF stand for in the context of cloud-native computing?

- A. Cloud Native Computing Foundation
- B. Comprehensive Network Computing Framework
- C. Containerized Network Configuration Facility
- D. Cloud Network Coordination Federation

## Question 15

What is the recommended approach for setting up continuous deployment of multiple applications using Argo CD?

- A. Creating a separate Application resource for each application and managing them individually.
- B. Defining an ApplicationSet that uses a generator to target multiple applications from a single configuration.
- C. Using a custom script to update Application resources whenever changes occur in the source repository.
- D. Deploying applications using Helm charts with the 'helm upgrade' command in a Cl pipeline.

## Question 16

In Kubernetes, which tool is specifically designed as a comprehensive service mesh to control, secure, and observe the interactions between microservices, apart from facilitating advanced traffic management?

- A. Traefik
- B. MetalLB
- C. istio
- D. Weave Net

## Question 17

In a GitOps-based Kubernetes environment, which action contradicts the methodology's core principles?

- A. Manually applying cluster changes using kubectl commands
- B. Storing all Kubernetes manifests in a version-controlled Git repository
- C. Automatically synchronizing deployments with updates from the Git repo
- D. Implementing declarative configuration for infrastructure as code

## Question 18

In Prometheus, which metric type represents a value that can arbitrarily go up or down, like temperature or memory usage?

- A. Counter
- B. Histogram
- C. Gauge
- D. Summary

## Question 19

Which product is built using the GitOps Toolkit, a set of composable APIs and specialised tools for building GitOps-based continuous delivery systems?

- A. Argo CD
- B. Jenkins X
- C. Flux
- D. Spinnaker

## Question 20 (Oral)

Which tool is typically used in combination with Prometheus to visualise and analyse data?

- A. Jenkins
- B. Grafana
- C. Docker
- D. Kubernetes Dashboard

## Question 21

Which Kubernetes resource defines the unit of work that the scheduler assigns to a node and consists of one or more tightly coupled containers?

- A. Deployment
- B. ReplicaSet
- C. Pod
- D. StatefulSet

## Question 22 (Oral)

Which of the following describes the Kubernetes ClusterIP service?

- A. Exposes an application on a static port across all nodes using their individual IP addresses
- B. Automatically provisions an external load balancer to direct traffic to backend pods
- C. Maps a service to an external DNS name for resolution outside the Kubernetes network
- D. Provides an internal virtual IP address only reachable by workloads within the Kubernetes environment

## Question 23 (Oral)

In a Kubernetes cluster, which kubectl command is used to mark a node as unschedulable so that no new Pods are scheduled onto it while leaving existing Pods running?

- A. kubectl drain node-1 --ignore-daemonsets --delete-emptydir-data
- B. kubectl cordon node-1
- C. kubectl taint nodes node-1 key=value:NoSchedule
- D. kubectl uncordon node-1

## Question 24

A developer has configured a Kubernetes Service to route traffic to their application. The service makes use of Kubernetes EndpointSlices that contain IP addresses pointing to the which type of Kubernetes Object?

- A. Pod
- B. Node
- C. Deployment
- D. Container

## Question 25 (Oral)

When decommissioning a Kubernetes node during a security incident, which method ensures minimal application disruption by gracefully terminating pods and enforcing budget constraints?

- A. Apply a NoExecute taint to the node and wait for automatic pod eviction
- B. Use kubectl rollout restart for all affected StatefulSets
- C. Force-delete the node using kubectl delete --grace-period=0
- D. Perform a controlled drain with kubectl drain and PDB checks

## Question 26

What are the primary modes of service discovery within a Kubernetes cluster?

- A. Load Balancers and Ingress Controllers
- B. Environment Variables and DNS
- C. ConfigMaps and Secrets
- D. Volumes and PersistentVolume Claims

## Question 27 (Oral)

When using kubectl logs, which command-line flag is used to specify a particular container inside a pod?

- A. --namespace or -n
- B. --stdin or -i
- C. --container or -c
- D. --selector or -l

## Question 28 (Oral)

When categorizing cloud-native tools for microservices architectures, Istio is primarily identified as which type of technology?

- A. Persistent Storage
- B. Container Orchestration
- C. CI/CD
- D. Service Mesh

## Question 29

For troubleshooting a Kubernetes application, which kubectl exec command accurately lists all environment variables in a specific container of a running pod?

- A. kubectl exec <pod> -c <container> -- env
- B. kubectl exec <pod> --env -c <container>
- C. kubectl exec <pod> -- /bin/sh -c 'printenv'
- D. kubectl exec <pod> -- cat /proc/self/environ

## Question 30

What are the four pillars of Cloud Native Architecture?

- A. Microservices, Containers, DevOps, CI/CD
- B. Virtual Machines, Containers, DevOps, CI/CD
- C. Microservices, Serverless, Agile, Containers
- D. Containers, DevOps, Big Data, Serverless

## Question 31

You run the command kubectl get pods -I app-web in a Kubernetes cluster. What does this command illustrate about the relationship between labels and selectors?

- A. The command creates a new label app=web on all existing pods
- B. The -I flag applies a label selector that filters pods based on their labels
- C. The -I flag edits pod labels so that all pods match app=web
- D. The command shows that labels can only be used with pods and not with other resource types

## Question 32

A company's security policy requires real-time vulnerability scanning on every physical and virtual machine in their hybrid cloud environment. Which Kubernetes resource ensures an identical security agent pod runs automatically on each cluster node, including new nodes added during auto-scaling events?

- A. DaemonSet
- B. StatefulSet
- C. Deployment
- D. ReplicaSet

## Question 33

Which component in Kubernetes automatically adjusts the number of nodes in a cluster based on the demands of the workloads?

- A. Horizontal Pod Autoscaler
- B. Vertical Pod Autoscaler
- C. Cluster Autoscaler
- D. Pod Disruption Budget

## Question 34

Which of the following is a primary security benefit of maintaining a Software Bill of Materials (SBOM)?

- A. It provides visibility into third-party components and their vulnerabilities.
- B. It reduces the cost of software licensing.
- C. It improves the performance of the application.
- D. It ensures compliance with data residency requirements.

## Question 35

In a standard Kubernetes cluster, which types of objects are directly targeted by a HorizontalPodAutoscaler (HPA) to adjust the number of running Pods?

- A. Individual Pods
- B. Deployments, ReplicaSets and StatefulSets
- C. ConfigMaps and Secrets
- D. Nodes in the cluster

## Question 36

In Kubernetes, how are resources like Pods and Services represented when being accessed or modified through the API server?

- A. Text Objects
- B. JSON Objects
- C. YAML Objects
- D. REST Objects

## Question 37

For a scalable web application in Kubernetes that requires zero-downtime updates and automatic rollback capabilities, which controller is most appropriate?

- A. Job
- B. CronJob
- C. ReplicaSet
- D. Deployment

## Question 38

In a Kubernetes cluster, what is the primary role of etcd?

- A. To balance load across multiple nodes
- B. To store configuration and state data for the cluster
- C. To manage network policies for pods
- D. To schedule and run containers on nodes

## Question 39

What option aligns to the 'traditional' workflow of a CI/CD pipeline, where "D" in CI/CD stands for Deployment?

- A. Build, Testing, Release, Delivery
- B. Testing, Build, Release, Deployment
- C. Build, Testing, Security, Deployment
- D. Build, Testing, Release, Deployment

## Question 40

What is the upper limit for total pods in a Kubernetes cluster?

- A. 120,000
- B. 180,000
- C. 150,000
- D. 220,000

## Question 41 (Oral)

To enforce uniform security policies across all worker nodes in a Kubernetes infrastructure, which controller guarantees that a dedicated pod is instantiated automatically on each node, even when the cluster scales horizontally?

- A. DaemonSet
- B. Job
- C. Deployment
- D. StatefulSet

## Question 42 (Oral)

What is the maximum number of nodes supported in a Kubernetes cluster?

- A. 2,000
- B. 5,000
- C. 8,000
- D. 12,000

## Question 43 (Oral)

On a Kubernetes worker node, which component ensures that containers within a Pod are running as specified?

- A. kubelet
- B. kube-controller-manager
- C. kube proxy
- D. container runtime

## Question 44

In Kubernetes, Pod Disruption Budgets (PDBs) were introduced to protect against voluntary disruptions. What is their primary function?

- A. Allocating persistent storage to pods
- B. Balancing load across different pods during high traffic
- C. Maintaining a minimum number of available replicas during voluntary disruptions
- D. Providing a mechanism for autoscaling pods based on resource usage

## Question 45

To set a namespace-level alert for Pods that deviate from the Pod Security Standards' baseline requirements, which kubectl command should be used?

- A. kubectl label --overwrite ns example pod-security.kubernetes.io/enforce=baseline
- B. kubectl annotate --overwrite ns example pod-security.kubernetes.io/warn=baseline
- C. kubectl label --overwrite ns example pod-security.kubernetes.io/audit=baseline
- D. kubectl label --overwrite ns example pod-security.kubernetes.io/warn=baseline

## Question 46

When a Kubernetes Pod remains in a non-ready state (0/1) despite running containers, which specific controller mechanism prevents it from receiving traffic?

- A. Readiness Probe
- B. Pod Disruption Budget
- C. Topology Spread Constraints
- D. StorageClass Commissions

## Question 47

What is the recommended Kubernetes configuration to universally enforce non-privileged pod execution across every namespace?

- A. Install a Network Policy in each namespace that blocks all incoming and outgoing traffic
- B. Activate the Pod Security Admission controller and apply the label 'pod-security.kubernetes.io/enforce: restricted' to every namespace
- C. Implement a ClusterRoleBinding granting the cluster-admin ClusterRole to the system:serviceaccounts group
- D. Set up a PodSecurity Policy that forbids privileged containers and configure it as the default for all namespaces

## Question 48

Which of the following are valid restart policies for containers in Kubernetes?

- A. Always, Never, Sometimes
- B. Always, Never, OnFailure
- C. Sometimes, Occasionally, OnFailure
- D. OnDemand, Always, Never

## Question 49

What is the approach cert-manager employs to enable applications in a Kubernetes cluster to automate TLS certificates?

- A. Storing certificates in Config Maps that applications access through volume mounts
- B. Injecting certificates directly into application pods using sidecar containers
- C. Exposing certificates via a custom API endpoint for dynamic retrieval by applications
- D. By generating and maintaining Kubernetes Secrets with certificates that other resources reference

## Question 50

In Kubernetes, what is the smallest unit of compute that you can define and manage?

- A. Cluster
- B. Node
- C. Pod
- D. Service

## Question 51

Which statement best describes a core difference between a Kubernetes Config Map and a Secret?

- A. Both ConfigMaps and Secrets are intended only for storing sensitive data like passwords and API keys
- B. A Config Map is intended for non-sensitive configuration data, while a Secret is intended for sensitive values that should be handled more securely by the cluster
- C. A Secret can only be mounted as a volume, while a Config Map can only be exposed as environment variables
- D. A ConfigMap is always encrypted at rest by default, while a Secret is always stored in plain text

## Question 52

What is the primary purpose of an Init Container in Kubernetes?

- A. To provide additional security measures for the main application container
- B. To initialise environment variables for the main application container
- C. To execute pre-start tasks or setup actions before the main application container starts
- D. To manage log files generated by the main application container

## Question 53

Which of the following is a valid example of semantic versioning?

- A. 1.2.3
- B. 1.2
- C. Version One
- D. 1.2-beta

## Question 54 (Oral)

In Kubernetes, which field within a Deployment's specification is used to define the Pod template that will be used to create Pods?

- A. spec.containers
- B. spec.replicas
- C. spec.template
- D. spec.selector

## Question 55 (Oral)

Within Kubernetes pod configuration, what is the principal purpose of utilizing a ConfigMap?

- A. Delivering non-confidential configuration data to containers via environment variables or volume mounts
- B. Managing sensitive credentials like API keys and database passwords
- C. Defining the command and arguments executed when the container starts
- D. Allocating persistent storage volumes for data preservation

## Question 56 (Oral)

In a default Kubernetes cluster with CoreDNS enabled, how are Service resources exposed through the internal DNS, and how do namespaces influence the DNS names that pods use to reach a Service?

- A. Each Service automatically gets a DNS record pointing directly to all node IPs, using the pattern service-name.node.cluster.local, and namespaces are ignored
- B. Services are not integrated with Kubernetes DNS, so pods must use Service IP addresses or environment variables instead of DNS names
- C. Kubernetes automatically creates DNS records that map names like service-name.namespace.svc.cluster.local to the Service's virtual IP, and pods can use shorter names like service-name for Services in the same namespace
- D. Each pod registers its own DNS name and Services just query DNS to discover pod IPs, so there is no DNS record for the Service itself

## Question 57 (Oral)

Which Kubernetes component is responsible for translating service names to IP addresses within the cluster network?

- A. CoreDNS
- B. kube proxy
- C. Ingress Controller
- D. Container Network Interface (CNI) plugin

## Question 58

What tool is commonly used for installing and managing applications in a Kubernetes cluster?

- A. Docker Compose
- B. Helm
- C. Kubernetes Dashboard
- D. kubectl

## Question 59

What is the primary function of the Gateway API within Kubernetes clusters?

- A. To automate scaling decisions for workloads based on network metrics
- B. To encrypt network traffic between pods using mutual TLS authentication
- C. To manage internal DNS resolution for service discovery across namespaces
- D. To provide a framework for controlling request routing to Kubernetes services

## Question 60 (Oral)

What does the node Selector field in a PodSpec use to place Pods on specific nodes in a Kubernetes cluster?

- A. The CPU and memory capacity of nodes
- B. Labels assigned to nodes
- C. The health status of nodes
- D. The geographic location of nodes

## Question 61

Which Kubernetes resource management mechanism specifically restricts the cumulative memory consumption across all workloads within a designated namespace?

- A. ResourceQuota
- B. PriorityClass
- C. NetworkPolicy
- D. HorizontalPodAutoscaler

## Question 62

In Kubernetes, what is the primary function of a CNI (Container Network Interface) plugin?

- A. Allow containers inside the same Pod to share a localhost network
- B. Enable Pods on separate nodes to communicate with each other
- C. Provide secure communication between the kubelet and the API server
- D. Handle traffic routing only for Pods scheduled on the same node

## Question 63

How do Roles and ClusterRoles differ in scope within Kubernetes RBAC?

- A. Roles are limited to a specific namespace, while ClusterRoles have cluster-wide applicability
- B. Roles can only control cluster-scoped resources, but ClusterRoles manage all resource types across namespaces
- C. A Role is bound exclusively to ServiceAccounts, whereas a ClusterRole can be bound to any subject
- D. ClusterRoles inherently cover every namespace by default, whereas Roles need binding to each namespace individually

## Question 64 (Oral)

In the context of cloud-native applications, which framework is recognised as the standardised interface specification for service meshes?

- A. ServiceMeshInterface (SMI)
- B. ServiceMeshArchitecture (SMA)
- C. ServiceMesh Protocol (SMP)
- D. ServiceMeshFramework (SMF)
