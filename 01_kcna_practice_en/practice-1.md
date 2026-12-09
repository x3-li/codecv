问题 1：
What is the reference implementation of the Open Container Initiative (OCI) runtime specification?

- docker 
- containerd 
- runc 
- CRI-O

问题 2：
In the context of cloud native environments, which persona primarily focuses on optimizing cloud costs and financial management?

- Devops 
- sysops 
- finops 
- netops

问题 3：
Which of the following is a lightweight container runtime specifically designed for Kubernetes, conforming to the Container Runtime Interface (CRI)?

- docker 
- containerd  
- CRI-O 
- LXC


问题 4：
Which part of the Kubernetes cluster is responsible for overall cluster management, including coordinating worker nodes?
- Kubelet
- Control Plane
- Kube-Controller-Manager
- kube Scheduler

问题 5：
In the Open Container Initiative (OCI) Specification, which areas are standardised?

- Container image format, runtime environment, and distribution
- Container runtime and orchestration tools
- Networking protocols and storage systems
- Cloud services models and virtualization technologies

问题 6：
In Kubernetes, which component is primarily responsible for managing a Node?

- kube Proxy
- Kubelet
- API Server
- Scheduler


问题 7：
During the phase when container images are being downloaded for a Pod in Kubernetes, what state is the Pod typically in?

- Running
- Pending
- Initializing
- Completed


问题 8：
In a cloud-native organisation, which role is primarily responsible for building and maintaining the underlying platform infrastructure, enabling application developers to deploy and run their services efficiently?

- System Administrators
- DevOps Engineers
- Platform Engineers
- Network Engineers


问题 9：
To enhance container security and efficiency in a production Kubernetes environment, which image build strategy aligns with industry best practices?
- Use small base images in a multi-stage build with pinned dependency checksums
- Use distroless images with frequently updated tags and debug packages included
- Use full OS base images with automatic vulnerability scanning during runtime
- Use multi-architecture images without signature verification for faster deployments


问题 10：
What is the primary purpose of kube-state-metrics in a Kubernetes cluster?
- To deploy and manage stateful applications
- To generate and expose cluster state data
- To balance the load across different nodes
- To monitor the network traffic between pods

问题 11：
A software company aims to implement an open storage standard to prevent vendor lock-in and ensure uniform storage compatibility across both open source and commercial platforms. Which Container Storage Interface (CSI) benefit most directly supports these open standards objectives?
- CSI integrates storage logic directly into each orchestrator's core, ensuring identical behavior across environments
- CSI supports proprietary drivers exclusively for Kubernetes, providing greater ecosystem integration
- CSI provides custom node-level plugins per storage vendor for orchestrators, streamlining cross-platform implementation
- CSI allows vendors to create solutions using open specifications, allowing storage to operate consistently without core adjustments

问题 12：
A development team is migrating their microservices to the cloud and needs to monitor request flows across services. They want a solution that shows the entire journey of a user request from frontend through backend services. Which cloud-native tool category specifically provides this end-to-end request visibility?
- Distributed Tracing
- CI/CD Pipeline
- Container Orchestrator
- Service Mesh


问题 13：
What is Ephemeral Storage in the context of Kubernetes?
- A persistent storage solution that retains data across pod restarts
- A temporary storage type that is tied to the lifecycle of a Pod
- A network storage system for long-term data retention
- A type of volume that is manually managed by the user

问题 14：
Which of the following options are metric types available in Prometheus?
- Counter, Gauge, Histogram, Summary
- Counter, Gauge, Timer, Histogram
- Counter, Rate, Histogram, Summary
- Counter, Gauge, Histogram, Rate

问题 15：
In Kubernetes, how do you add persistent storage to a Pod?
- By defining a PersistentVolumeClaim in the Pod specification
- By attaching a StorageClass directly to the Pod
- By creating a ConfigMap for storage configuration
- By using a DaemonSet to manage storage across Pods

问题 16：
In Kubernetes, which security-focused tool is commonly used for runtime security monitoring and detection of anomalous activities within containers and pods?
- Falco
- istio
- Prometheus
- Helm

问题 17：
Which of the following provides highly scalable distributed storage with support for block, object, and file interfaces?
- Rook
- GlusterFS
- Ceph
- OpenEBS

问题 18：
In Kubernetes, through which mechanism is a service account token made accessible to a Pod?
- As an environment variable named KUBERNETES_SERVICE_ACCOUNT_TOKEN
- Via direct API requests to the Kubernetes control plane
- A file containing the token is mounted at /var/run/secrets/kubernetes.io/serviceaccount/token
- Through a persistent volume claim storing service credentials

问题 19：
What are the three maturity stages a project passes through within the Cloud Native Computing Foundation (CNCF)?
- Sandbox, Incubating, Graduated
- Alpha, Beta, Stable
- Proposal, Active, Archived
- Development, Production, Legacy



问题 20：
What does the acronym OIDC stand for in the context of authentication and authorization?
- Open Identity Connectivity
- Object Identity and Configuration
- OpenID Connect
- Operational Identity Coordination

问题 21：
A cloud native professional spends their time organizing local meetups to demonstrate CNCF project usage, giving talks at conferences to promote cloud native technologies, and mentoring new contributors in the community. Based on these activities, which CNCF role is this individual most likely fulfilling?
- Project Maintainers
- CNCF Ambassador
- Technical Oversight Committee (TOC)
- Special Interest Group (SIG)

问题 22：
What statement is correct regarding the Open Policy Agent (OPA) in the context of Kubernetes?
- OPA is primarily used for load balancing and traffic management in Kubernetes
- Kubernetes can use OPA to validate requests and apply policies across the cluster
- OPA is a tool for managing persistent storage in Kubernetes environments
- It is a Kubernetes service mesh used for inter-service communication

问题 23：
Which of the following is a CNCF project that focuses on providing monitoring and alerting capabilities in a cloud-native environment?



问题 24：
Which kubectl command applies a label to generate warnings for Pods in a namespace that violate the baseline Pod Security Standards?
- kubectl annotate --overwrite ns example pod-security.kubernetes.io/warn=baseline
- kubectl label --overwrite ns example pod-security.kubernetes.io/warn=baseline
- kubectl label --overwrite cluster pod-security.kubernetes.io/enforce=baseline
- kubectl apply -f pod-security-baseline-warning.yaml

问题 25：
In Kubernetes, what is an Endpoint primarily used to represent?
- The storage capacity available to a Pod
- The network policies applied to a service
- The IP addresses and ports of the Pods backing a Service
- The URL of the Kubernetes API server

问题 26：
In a Kubernetes cluster, the security team has applied the Restricted Pod Security level to a multi-tenant namespace. Which set of characteristics best describes this policy?
- Requires pods to run as non-root, disallows privilege escalation, blocks hostPath and host networking, and enforces seccomp and capability restrictions
- Allows pods to run as root but blocks obvious privilege-escalation mechanisms while permitting most common application workloads
- Places almost no limits on pod configuration, allowing privileged containers, host namespaces, and broad hostPath access
- Focuses on recording policy violations in logs without stopping non-compliant pods from being created

问题 27：
In Kubernetes, what are Service Endpoints primarily used for?
- Configuring load balancing and routing rules for ingress traffic
- Storing encrypted secrets and configuration data
- Tracking the IP addresses and ports of Pods associated with a Service
- Scheduling automated backup and maintenance tasks

问题 28：
To enforce the Restricted profile of the Pod Security Standards across all pods in a namespace, which Kubernetes resource should be configured?
- Create a Resource Quota that limits the number of pods in the namespace.
- Install a MutatingWebhookConfiguration that adds security contexts to pods.
- Define a PodSecurityAdmission configuration that applies the Restricted profile to the namespace.
- Apply a Label to the namespace that enables the Restricted profile.


问题 29：
In a Kubernetes cluster, which component is responsible for routing traffic for services and managing IP rules?
- Kubelet
- kube Proxy
- API Server
- Etcd

问题 30：
In a Kubernetes cluster architecture, which component acts as the central management entity, processing RESTful requests to manage and control the various resources within the cluster?


问题 31：
What does IaC stand for in the context of cloud computing and DevOps?
- Internet and Connectivity
- Infrastructure as Code
- Integrated Application Control
- Information and Compliance


问题 32：
In Kubernetes, which of the following accurately describes the functional separation between control-plane and worker nodes?
- Control-plane nodes are responsible for running user applications, while worker nodes manage the etcd database and API server.
- Worker nodes handle the scheduling of pods and manage cluster state, whereas control-plane nodes are only used for load balancing.
- manage Control-plane nodes orchestrate the cluster, maintain the desired state, and ma scheduling, while worker nodes run the pods and containers.
- Control-plane nodes and worker nodes share all responsibilities equally in a fully distributed architecture.



问题 33：
In a cloud-native environment, which persona is typically responsible for the creation and execution of an incident management procedure?
- DevOps Engineer
- Cloud Architect
- Site Reliability Engineer (SRE)
- Security Analyst



问题 34：
What configuration approach enables continuous deployment of applications using an Argo CD ApplicationSet?




问题 35：
In a Kubernetes cluster running multiple Ingress Controllers, how should you configure an Ingress resource so that it is handled by a specific controller?

- Add a label to the Ingress namespace with the name of the desired controller
- Annotate the Service backing the Ingress with the desired controller name
- Set spec.ingressClassName on the Ingress to the name of the desired IngressClass
- Schedule the Ingress Controller pods only on specific nodes using nodeSelector


问题 36：
What is the name of the infrastructure and application delivery approach that uses version-controlled source repositories as the authoritative source for declarative management?

- Continuous Deployment
- GitOps
- Infrastructure as Code
- Continuous Integration


问题 37：
What is the primary role of the Ingress API in a Kubernetes cluster?

- To expose each Service with its own dedicated external IP using NodePort or LoadBalancer
- To manage cluster networking between Pods on different nodes
- To define HTTP/HTTPS routing rules that expose multiple Services through a single external endpoint
- To handle DNS registration for all Services in the cluster


问题 38：
In a Kubernetes node, which component is directly responsible for running containers?

- Container Runtime
- Kubelet
- It was Proxy
- Etcd


问题 39：
A Kubernetes cluster has nodes labeled with 'gpu=true' for GPU-equipped nodes. A team needs to run a Pod that requires a GPU and must run on one of these nodes. Which node affinity configuration ensures the Pod is scheduled only on a node with the GPU label?

- Require node with label 'gpu=true'
- Prefer node with label 'gpu=true'
- Require node without label 'gpu=true'
- Prefer node without label 'gpu=true'



问题 40：
In a Kubernetes cluster, which component runs on every node to manage the lifecycle of containers?

- API Server
- It was Proxy
- Kubelet
- Scheduler



问题 41：
A healthcare company uses Kubernetes to manage a cluster with nodes labeled 'environment: prod' for patient data processing and 'environment: dev' for testing. They need to deploy a sensitive Pod that must run exclusively on production nodes. Which Pod scheduling configuration ensures this?

- Set node affinity to balance Pods across all nodes for load optimization
- Configure node affinity with required During SchedulingIgnored During Execution to match 'environment: prod'
- Add a toleration to the Pod for taints applied to dev nodes
- Use pod anti-affinity to prevent scheduling on dev nodes




问题 42：
A healthcare application requires Kubernetes Pods to run only on nodes tagged with 'data-classification: confidential' to meet regulatory requirements. Which configuration ensures strict adherence to this policy?

- Use a nodeSelector with the label 'data-classification: confidential' in the Pod template
- Set explicit resource requests and limits for CPU and memory in the Pod specification
- Define Pod affinity rules to co-locate with existing Pods handling confidential data
- Apply a PodDisruption Budget to minimize disruptions on nodes with confidential data



问题 43：
In Kubernetes, what is a 'sidecar' container?

- A container that runs alongside the main container to handle administrative tasks
- The main container in a Pod responsible for the primary workload
- A backup container that takes over if the main container fails
- A container that manages network traffic for the Pod




问题 44：
As Kubernetes has evolved, which API standardizes the configuration of L4 and L7 traffic management, including load balancing and TLS, while allowing for vendor-specific implementations?

- Gateway API
- NetworkPolicy
- Service
- Container Network Interface (CNI)

问题 45：
What are the core features typically provided by a service mesh in a cloud-native environment?

- Managing network traffic between services
- Managing storage volumes and persistent data
- Scheduling and running batch jobs
- Monitoring and logging network traffic

问题 46：
What takes place in a Kubernetes cluster when a CronJob reaches its scheduled execution time?

- The kubelet instantly starts a container whenever the CronJob schedule is triggered
- The CronJob controller spawns a Job, which is then processed by the Job controller to create a Pod
- The API server directly runs the CronJob and spins up a Pod immediately
- The scheduler assigns the CronJob to a node and launches a Pod on that node


问题 47：
How would you adjust a Kubernetes Deployment named 'cache' to run exactly 7 instances using kubectl?

- kubectl modify deployment/cache --instances=7
- kubectl resize deployment cache --count=7
- kubectl scale deployment/cache --replicas=7
- kubectl update deployment/cache --pods=7


问题 48：
Which resources are commonly cleaned up automatically by the Kubernetes garbage collector?

- Orphaned ReplicaSets, Completed Jobs, Terminated Pods
- Active ReplicaSets, Service Accounts, Running Pods
- Bound PersistentVolumes, Current Deployments, Horizontal PodAutoscalers
- Ingress Resources, CronJobs, Active Services

问题 49：
Which kubectl command is used to view the logs of a terminated container in a multi-container pod in Kubernetes?

- kubectl logs [pod-name] -c [container-name] -p
- kubectl describe pod [pod-name]
- kubectl get logs [pod-name] -c [container-name]
- kubectl exec [pod-name] -c [container-name] -- logs

问题 50：
For how long is the Kubernetes API guaranteed to be backward compatible following a release?

问题 51：
In a Kubernetes environment, which software is widely used as a lightweight proxy to handle the
traffic management between microservices?
- Envoy
- Prometheus
- Grafana
- Fluentd

问题 52：
Which architectural pattern in cloud computing allows you to build and run applications and services without managing infrastructure, typically billed based on usage rather than pre-allocated capacity?

- Microservices
- Serverless
- Containerization
- Service-Oriented Architecture (SOA)

问题 53：
What is the primary function of a Config Map in Kubernetes pod configuration?

- Supplying non-sensitive settings to containers through environment variables or mounted files
- Storing encrypted secrets for secure access by application containers
- Directly managing network policies between pods across different nodes
- Defining compute resource quotas for namespaces and clusters


问题 54：
In a Kubernetes cluster, several Pods report 'temporary failure in name resolution' when calling an internal service. What is the most effective first step to verify whether cluster DNS is working correctly from the Pod perspective?

- Use kubectl describe on the CoreDNS Deployment and check its logs for errors
- Exec into one of the failing Pods or start a temporary debug Pod and run dig or nslookup for the target service name
- Restart the kubelet on all worker nodes to refresh DNS configuration
- Delete and recreate the kube-dns or CoreDNS Deployment to force a fresh configuration

问题 55：
A Kubernetes cluster has 20 nodes, but you want to run exactly 5 instances of a stateless frontend service, independent of how many nodes are in the cluster. You also want Kubernetes to handle rolling updates to new image versions. Which Kubernetes resource should manage this frontend service?

- DaemonSet
- Deployment
- StatefulSet
- Pod

问题 56：
What is a fundamental difference in how Helm and Kustomize handle environment-specific configurations?
- Helm uses a patching mechanism to overlay changes, while Kustomize uses value substitution in templates.
- Kustomize allows defining environment-specific patches without altering the base, whereas Helm uses value files to parameterize templates.
- Helm requires manual patching for each environment, while Kustomize automatically generates environment-specific manifests.
- Kustomize is limited to single-environment deployments, whereas Helm supports multi-environment deployments natively.


问题 57：
A financial services firm must deploy Kubernetes Pods exclusively on nodes labeled 'compliance:
pci-dss' for audit purposes. Which configuration enforces this requirement?

- Specify nodeSelector: 'compliance: pci-dss' in the Pod spec
- Add a toleration for taint 'compliance: pci-dss' on the Pod
- Configure a HorizontalPodAutoscaler targeting labeled nodes
- Mount a ConfigMap containing node label constraints as environment variables



问题 58：
What is the maximum number of pods allowed per node in Kubernetes?


问题 59：
In a Kubernetes cluster, which API feature and configuration most directly prevent pods from running with elevated privileges across all namespaces and is the best practice?

A .Enable the Pod Security Admission controller and label all namespaces with pod-security.kubernetes.io/enforce=restricted
B .Use a PodSecurity Policy to restrict elevated privileges
C .Configure a ClusterRoleBinding that grants cluster-admin to all service accounts
D .Use a NetworkPolicy in each namespace that denies all ingress and egress traffic


问题 60：

What is true about Pod-to-Pod communication within the same node in Kubernetes?
A .It is facilitated through a dedicated messaging queue
B .Pods require Network Address Translation (NAT) for this communication
C .Pods use direct, NAT-less networking for communication on the same node
D .Communication between Pods on the same node is not possible without external routing

问题 61：
During a deployment of a real-time analytics platform on Kubernetes, the data-ingester pods are stuck in CrashLoopBackOff. As the site reliability engineer, which action should you prioritize to identify the cause?


问题 62：
In the context of Kubernetes configuration files and manifests, what types of objects are Services and Pods typically represented as?

选项
- json object
- text object
- yaml object

问题 63：
In Kubernetes, which authorization mode is known for offering detailed control over what specific actions can be performed on different resources within the cluster?


问题 64：
Which API group must be available in the cluster for resource metrics (CPU and memory) to be queried?
选项
A .stats.k8s.io
B .monitoring.k8s.io
C .metrics.k8s.io
D .resources.k8s.io



