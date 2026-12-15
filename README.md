# DevOps IA-2 Lab Repository (`ia2`)

All 6 IA-2 laboratory programs + mobile/laptop revision guide (`devops_ia2_revision_guide.html`).

## Contents

| Folder | Experiment | Key Files |
| :--- | :--- | :--- |
| `4-terraform/` | Exp 04: Terraform IaC + Docker | `main.tf`, `steps.txt` |
| `5-kubernetes/` | Exp 05: Kubernetes Deployment & NodePort | `Dockerfile`, `index.html`, `deployment.yml`, `service.yml` |
| `6-selenium/` | Exp 06: Selenium + Maven Java | `pom.xml`, `src/main/java/AFT/ioncudos.java` |
| `7-webhooks/` | Exp 07: Jenkins Pipeline + GitHub Webhooks | `App.java`, `AppTest.java`, `Jenkinsfile` |
| `8-postman/` | Exp 08: Postman + Docker REST API | `DevOps-Lab-Postman-Docker-Guide.pdf`, `commands-and-tests.txt` |
| `10-auto-docker/` | Exp 10: Automated Docker Image Lifecycle | `app.py`, `Dockerfile`, `Jenkinsfile` |

## Clone Only One Folder (Git Sparse Checkout)

```bash
git clone --filter=blob:none --sparse https://github.com/ommd3076/ia2.git
cd ia2
git sparse-checkout set "5-kubernetes"
```

> **Note for Jenkins SCM (`7-webhooks` / `10-auto-docker`):** In Jenkins `Pipeline script from SCM`, Jenkins clones the repo root. Either point Jenkins to a standalone repo (e.g. `ommd3076/jenkins-ci-ia-prep`) with Script Path `Jenkinsfile`, or set Script Path to `7-webhooks/Jenkinsfile` and wrap `bat` steps in `dir('7-webhooks') { ... }`.