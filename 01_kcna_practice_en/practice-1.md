## Question 1

What is the reference implementation of the Open Container Initiative (OCI) runtime specification?

- A. docker
- B. containerd
- C. runc
- D. CRI-O

## Question 2

In the context of cloud native environments, which persona primarily focuses on optimizing cloud costs and financial management?

- A. Devops
- B. sysops
- C. finops
- D. netops

## Question 3

Which of the following is a lightweight container runtime specifically designed for Kubernetes, conforming to the Container Runtime Interface (CRI)?

- A. docker
- B. containerd
- C. CRI-O
- D. LXC

## Question 4

Which part of the Kubernetes cluster is responsible for overall cluster management, including coordinating worker nodes?

- A. Kubelet
- B. Control Plane
- C. Kube-Controller-Manager
- D. kube Scheduler

## Question 5

In the Open Container Initiative (OCI) Specification, which areas are standardised?

- A. Container image format, runtime environment, and distribution
- B. Container runtime and orchestration tools
- C. Networking protocols and storage systems
- D. Cloud services models and virtualization technologies

## Question 6

In Kubernetes, which component is primarily responsible for managing a Node?

- A. kube Proxy
- B. Kubelet
- C. API Server
- D. Scheduler

## Question 7

During the phase when container images are being downloaded for a Pod in Kubernetes, what state is the Pod typically in?

- A. Running
- B. Pending
- C. Initializing
- D. Completed

## Question 8

In a cloud-native organisation, which role is primarily responsible for building and maintaining the underlying platform infrastructure, enabling application developers to deploy and run their services efficiently?

- A. System Administrators
- B. DevOps Engineers
- C. Platform Engineers
- D. Network Engineers

## Question 9

To enhance container security and efficiency in a production Kubernetes environment, which image build strategy aligns with industry best practices?

- A. Use small base images in a multi-stage build with pinned dependency checksums
- B. Use distroless images with frequently updated tags and debug packages included
- C. Use full OS base images with automatic vulnerability scanning during runtime
- D. Use multi-architecture images without signature verification for faster deployments

## Question 10

What is the primary purpose of kube-state-metrics in a Kubernetes cluster?

- A. To deploy and manage stateful applications
- B. To generate and expose cluster state data
- C. To balance the load across different nodes
- D. To monitor the network traffic between pods

## Question 11

A software company aims to implement an open storage standard to prevent vendor lock-in and ensure uniform storage compatibility across both open source and commercial platforms. Which Container Storage Interface (CSI) benefit most directly supports these open standards objectives?

- A. CSI integrates storage logic directly into each orchestrator's core, ensuring identical behavior across environments
- B. CSI supports proprietary drivers exclusively for Kubernetes, providing greater ecosystem integration
- C. CSI provides custom node-level plugins per storage vendor for orchestrators, streamlining cross-platform implementation
- D. CSI allows vendors to create solutions using open specifications, allowing storage to operate consistently without core adjustments

## Question 12

A development team is migrating their microservices to the cloud and needs to monitor request flows across services. They want a solution that shows the entire journey of a user request from frontend through backend services. Which cloud-native tool category specifically provides this end-to-end request visibility?

- A. Distributed Tracing
- B. CI/CD Pipeline
- C. Container Orchestrator
- D. Service Mesh

## Question 13

What is Ephemeral Storage in the context of Kubernetes?

- A. A persistent storage solution that retains data across pod restarts
- B. A temporary storage type that is tied to the lifecycle of a Pod
- C. A network storage system for long-term data retention
- D. A type of volume that is manually managed by the user

## Question 14

Which of the following options are metric types available in Prometheus?

- A. Counter, Gauge, Histogram, Summary
- B. Counter, Gauge, Timer, Histogram
- C. Counter, Rate, Histogram, Summary
- D. Counter, Gauge, Histogram, Rate

## Question 15

In Kubernetes, how do you add persistent storage to a Pod?

- A. By defining a PersistentVolumeClaim in the Pod specification
- B. By attaching a StorageClass directly to the Pod
- C. By creating a ConfigMap for storage configuration
- D. By using a DaemonSet to manage storage across Pods

## Question 16

In Kubernetes, which security-focused tool is commonly used for runtime security monitoring and detection of anomalous activities within containers and pods?

- A. Falco
- B. istio
- C. Prometheus
- D. Helm

## Question 17

Which of the following provides highly scalable distributed storage with support for block, object, and file interfaces?

- A. Rook
- B. GlusterFS
- C. Ceph
- D. OpenEBS

## Question 18

In Kubernetes, through which mechanism is a service account token made accessible to a Pod?

- A. As an environment variable named KUBERNETES_SERVICE_ACCOUNT_TOKEN
- B. Via direct API requests to the Kubernetes control plane
- C. A file containing the token is mounted at /var/run/secrets/kubernetes.io/serviceaccount/token
- D. Through a persistent volume claim storing service credentials

## Question 19

What are the three maturity stages a project passes through within the Cloud Native Computing Foundation (CNCF)?

- A. Sandbox, Incubating, Graduated
- B. Alpha, Beta, Stable
- C. Proposal, Active, Archived
- D. Development, Production, Legacy

## Question 20

What does the acronym OIDC stand for in the context of authentication and authorization?

- A. Open Identity Connectivity
- B. Object Identity and Configuration
- C. OpenID Connect
- D. Operational Identity Coordination

## Question 21

A cloud native professional spends their time organizing local meetups to demonstrate CNCF project usage, giving talks at conferences to promote cloud native technologies, and mentoring new contributors in the community. Based on these activities, which CNCF role is this individual most likely fulfilling?

- A. Project Maintainers
- B. CNCF Ambassador
- C. Technical Oversight Committee (TOC)
- D. Special Interest Group (SIG)

## Question 22

What statement is correct regarding the Open Policy Agent (OPA) in the context of Kubernetes?

- A. OPA is primarily used for load balancing and traffic management in Kubernetes
- B. Kubernetes can use OPA to validate requests and apply policies across the cluster
- C. OPA is a tool for managing persistent storage in Kubernetes environments
- D. It is a Kubernetes service mesh used for inter-service communication

## Question 23

Which of the following is a CNCF project that focuses on providing monitoring and alerting capabilities in a cloud-native environment?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 24

Which kubectl command applies a label to generate warnings for Pods in a namespace that violate the baseline Pod Security Standards?

- A. kubectl annotate --overwrite ns example pod-security.kubernetes.io/warn=baseline
- B. kubectl label --overwrite ns example pod-security.kubernetes.io/warn=baseline
- C. kubectl label --overwrite cluster pod-security.kubernetes.io/enforce=baseline
- D. kubectl apply -f pod-security-baseline-warning.yaml

## Question 25

In Kubernetes, what is an Endpoint primarily used to represent?

- A. The storage capacity available to a Pod
- B. The network policies applied to a service
- C. The IP addresses and ports of the Pods backing a Service
- D. The URL of the Kubernetes API server

## Question 26

In a Kubernetes cluster, the security team has applied the Restricted Pod Security level to a multi-tenant namespace. Which set of characteristics best describes this policy?

- A. Requires pods to run as non-root, disallows privilege escalation, blocks hostPath and host networking, and enforces seccomp and capability restrictions
- B. Allows pods to run as root but blocks obvious privilege-escalation mechanisms while permitting most common application workloads
- C. Places almost no limits on pod configuration, allowing privileged containers, host namespaces, and broad hostPath access
- D. Focuses on recording policy violations in logs without stopping non-compliant pods from being created

## Question 27

In Kubernetes, what are Service Endpoints primarily used for?

- A. Configuring load balancing and routing rules for ingress traffic
- B. Storing encrypted secrets and configuration data
- C. Tracking the IP addresses and ports of Pods associated with a Service
- D. Scheduling automated backup and maintenance tasks

## Question 28

To enforce the Restricted profile of the Pod Security Standards across all pods in a namespace, which Kubernetes resource should be configured?

- A. Create a Resource Quota that limits the number of pods in the namespace.
- B. Install a MutatingWebhookConfiguration that adds security contexts to pods.
- C. Define a PodSecurityAdmission configuration that applies the Restricted profile to the namespace.
- D. Apply a Label to the namespace that enables the Restricted profile.

## Question 29

In a Kubernetes cluster, which component is responsible for routing traffic for services and managing IP rules?

- A. Kubelet
- B. kube Proxy
- C. API Server
- D. Etcd

## Question 30

In a Kubernetes cluster architecture, which component acts as the central management entity, processing RESTful requests to manage and control the various resources within the cluster?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 31

What does IaC stand for in the context of cloud computing and DevOps?

- A. Internet and Connectivity
- B. Infrastructure as Code
- C. Integrated Application Control
- D. Information and Compliance

## Question 32

In Kubernetes, which of the following accurately describes the functional separation between control-plane and worker nodes?

- A. Control-plane nodes are responsible for running user applications, while worker nodes manage the etcd database and API server.
- B. Worker nodes handle the scheduling of pods and manage cluster state, whereas control-plane nodes are only used for load balancing.
- C. manage Control-plane nodes orchestrate the cluster, maintain the desired state, and ma scheduling, while worker nodes run the pods and containers.
- D. Control-plane nodes and worker nodes share all responsibilities equally in a fully distributed architecture.

## Question 33

In a cloud-native environment, which persona is typically responsible for the creation and execution of an incident management procedure?

- A. DevOps Engineer
- B. Cloud Architect
- C. Site Reliability Engineer (SRE)
- D. Security Analyst

## Question 34

What configuration approach enables continuous deployment of applications using an Argo CD ApplicationSet?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 35

In a Kubernetes cluster running multiple Ingress Controllers, how should you configure an Ingress resource so that it is handled by a specific controller?

- A. Add a label to the Ingress namespace with the name of the desired controller
- B. Annotate the Service backing the Ingress with the desired controller name
- C. Set spec.ingressClassName on the Ingress to the name of the desired IngressClass
- D. Schedule the Ingress Controller pods only on specific nodes using nodeSelector

## Question 36

What is the name of the infrastructure and application delivery approach that uses version-controlled source repositories as the authoritative source for declarative management?

- A. Continuous Deployment
- B. GitOps
- C. Infrastructure as Code
- D. Continuous Integration

## Question 37

What is the primary role of the Ingress API in a Kubernetes cluster?

- A. To expose each Service with its own dedicated external IP using NodePort or LoadBalancer
- B. To manage cluster networking between Pods on different nodes
- C. To define HTTP/HTTPS routing rules that expose multiple Services through a single external endpoint
- D. To handle DNS registration for all Services in the cluster

## Question 38

In a Kubernetes node, which component is directly responsible for running containers?

- A. Container Runtime
- B. Kubelet
- C. It was Proxy
- D. Etcd

## Question 39

A Kubernetes cluster has nodes labeled with 'gpu=true' for GPU-equipped nodes. A team needs to run a Pod that requires a GPU and must run on one of these nodes. Which node affinity configuration ensures the Pod is scheduled only on a node with the GPU label?

- A. Require node with label 'gpu=true'
- B. Prefer node with label 'gpu=true'
- C. Require node without label 'gpu=true'
- D. Prefer node without label 'gpu=true'

## Question 40

In a Kubernetes cluster, which component runs on every node to manage the lifecycle of containers?

- A. API Server
- B. It was Proxy
- C. Kubelet
- D. Scheduler

## Question 41

A healthcare company uses Kubernetes to manage a cluster with nodes labeled 'environment: prod' for patient data processing and 'environment: dev' for testing. They need to deploy a sensitive Pod that must run exclusively on production nodes. Which Pod scheduling configuration ensures this?

- A. Set node affinity to balance Pods across all nodes for load optimization
- B. Configure node affinity with required During SchedulingIgnored During Execution to match 'environment: prod'
- C. Add a toleration to the Pod for taints applied to dev nodes
- D. Use pod anti-affinity to prevent scheduling on dev nodes

## Question 42

A healthcare application requires Kubernetes Pods to run only on nodes tagged with 'data-classification: confidential' to meet regulatory requirements. Which configuration ensures strict adherence to this policy?

- A. Use a nodeSelector with the label 'data-classification: confidential' in the Pod template
- B. Set explicit resource requests and limits for CPU and memory in the Pod specification
- C. Define Pod affinity rules to co-locate with existing Pods handling confidential data
- D. Apply a PodDisruption Budget to minimize disruptions on nodes with confidential data

## Question 43

In Kubernetes, what is a 'sidecar' container?

- A. A container that runs alongside the main container to handle administrative tasks
- B. The main container in a Pod responsible for the primary workload
- C. A backup container that takes over if the main container fails
- D. A container that manages network traffic for the Pod

## Question 44

As Kubernetes has evolved, which API standardizes the configuration of L4 and L7 traffic management, including load balancing and TLS, while allowing for vendor-specific implementations?

- A. Gateway API
- B. NetworkPolicy
- C. Service
- D. Container Network Interface (CNI)

## Question 45

What are the core features typically provided by a service mesh in a cloud-native environment?

- A. Managing network traffic between services
- B. Managing storage volumes and persistent data
- C. Scheduling and running batch jobs
- D. Monitoring and logging network traffic

## Question 46

What takes place in a Kubernetes cluster when a CronJob reaches its scheduled execution time?

- A. The kubelet instantly starts a container whenever the CronJob schedule is triggered
- B. The CronJob controller spawns a Job, which is then processed by the Job controller to create a Pod
- C. The API server directly runs the CronJob and spins up a Pod immediately
- D. The scheduler assigns the CronJob to a node and launches a Pod on that node

## Question 47

How would you adjust a Kubernetes Deployment named 'cache' to run exactly 7 instances using kubectl?

- A. kubectl modify deployment/cache --instances=7
- B. kubectl resize deployment cache --count=7
- C. kubectl scale deployment/cache --replicas=7
- D. kubectl update deployment/cache --pods=7

## Question 48

Which resources are commonly cleaned up automatically by the Kubernetes garbage collector?

- A. Orphaned ReplicaSets, Completed Jobs, Terminated Pods
- B. Active ReplicaSets, Service Accounts, Running Pods
- C. Bound PersistentVolumes, Current Deployments, Horizontal PodAutoscalers
- D. Ingress Resources, CronJobs, Active Services

## Question 49

Which kubectl command is used to view the logs of a terminated container in a multi-container pod in Kubernetes?

- A. kubectl logs [pod-name] -c [container-name] -p
- B. kubectl describe pod [pod-name]
- C. kubectl get logs [pod-name] -c [container-name]
- D. kubectl exec [pod-name] -c [container-name] -- logs

## Question 50

For how long is the Kubernetes API guaranteed to be backward compatible following a release?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 51

In a Kubernetes environment, which software is widely used as a lightweight proxy to handle the traffic management between microservices?

- A. Envoy
- B. Prometheus
- C. Grafana
- D. Fluentd

## Question 52

Which architectural pattern in cloud computing allows you to build and run applications and services without managing infrastructure, typically billed based on usage rather than pre-allocated capacity?

- A. Microservices
- B. Serverless
- C. Containerization
- D. Service-Oriented Architecture (SOA)

## Question 53

What is the primary function of a Config Map in Kubernetes pod configuration?

- A. Supplying non-sensitive settings to containers through environment variables or mounted files
- B. Storing encrypted secrets for secure access by application containers
- C. Directly managing network policies between pods across different nodes
- D. Defining compute resource quotas for namespaces and clusters

## Question 54

In a Kubernetes cluster, several Pods report 'temporary failure in name resolution' when calling an internal service. What is the most effective first step to verify whether cluster DNS is working correctly from the Pod perspective?

- A. Use kubectl describe on the CoreDNS Deployment and check its logs for errors
- B. Exec into one of the failing Pods or start a temporary debug Pod and run dig or nslookup for the target service name
- C. Restart the kubelet on all worker nodes to refresh DNS configuration
- D. Delete and recreate the kube-dns or CoreDNS Deployment to force a fresh configuration

## Question 55

A Kubernetes cluster has 20 nodes, but you want to run exactly 5 instances of a stateless frontend service, independent of how many nodes are in the cluster. You also want Kubernetes to handle rolling updates to new image versions. Which Kubernetes resource should manage this frontend service?

- A. DaemonSet
- B. Deployment
- C. StatefulSet
- D. Pod

## Question 56

What is a fundamental difference in how Helm and Kustomize handle environment-specific configurations?

- A. Helm uses a patching mechanism to overlay changes, while Kustomize uses value substitution in templates.
- B. Kustomize allows defining environment-specific patches without altering the base, whereas Helm uses value files to parameterize templates.
- C. Helm requires manual patching for each environment, while Kustomize automatically generates environment-specific manifests.
- D. Kustomize is limited to single-environment deployments, whereas Helm supports multi-environment deployments natively.

## Question 57

A financial services firm must deploy Kubernetes Pods exclusively on nodes labeled 'compliance: pci-dss' for audit purposes. Which configuration enforces this requirement?

- A. Specify nodeSelector: 'compliance: pci-dss' in the Pod spec
- B. Add a toleration for taint 'compliance: pci-dss' on the Pod
- C. Configure a HorizontalPodAutoscaler targeting labeled nodes
- D. Mount a ConfigMap containing node label constraints as environment variables

## Question 58

What is the maximum number of pods allowed per node in Kubernetes?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 59

In a Kubernetes cluster, which API feature and configuration most directly prevent pods from running with elevated privileges across all namespaces and is the best practice?

- A. Enable the Pod Security Admission controller and label all namespaces with pod-security.kubernetes.io/enforce=restricted
- B. Use a PodSecurity Policy to restrict elevated privileges
- C. Configure a ClusterRoleBinding that grants cluster-admin to all service accounts
- D. Use a NetworkPolicy in each namespace that denies all ingress and egress traffic

## Question 60

What is true about Pod-to-Pod communication within the same node in Kubernetes?

- A. It is facilitated through a dedicated messaging queue
- B. Pods require Network Address Translation (NAT) for this communication
- C. Pods use direct, NAT-less networking for communication on the same node
- D. Communication between Pods on the same node is not possible without external routing

## Question 61

During a deployment of a real-time analytics platform on Kubernetes, the data-ingester pods are stuck in CrashLoopBackOff. As the site reliability engineer, which action should you prioritize to identify the cause?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 62

In the context of Kubernetes configuration files and manifests, what types of objects are Services and Pods typically represented as?

- A. json object
- B. text object
- C. yaml object
- D. _Option missing from the source._

## Question 63

In Kubernetes, which authorization mode is known for offering detailed control over what specific actions can be performed on different resources within the cluster?

- A. _Option missing from the source._
- B. _Option missing from the source._
- C. _Option missing from the source._
- D. _Option missing from the source._

## Question 64

Which API group must be available in the cluster for resource metrics (CPU and memory) to be queried?

- A. stats.k8s.io
- B. monitoring.k8s.io
- C. metrics.k8s.io
- D. resources.k8s.io
