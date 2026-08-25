import React, { useEffect, useState } from "react";
import ProposalForm from "./ProposalForm";

function ProjectDetails({ projectId, onBack }) {
  const [project, setProject] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showProposalForm, setShowProposalForm] = useState(false);

  useEffect(() => {
    fetch(`http://localhost:8080/api/projects/${projectId}`)
      .then(async (response) => {
        if (!response.ok) {
          const data = await response.json().catch(() => ({}));

          throw new Error(
            data.message ||
              `Project not found with ID: ${projectId}`
          );
        }

        return response.json();
      })
      .then((data) => {
        setProject(data);
        setLoading(false);
      })
      .catch((err) => {
        setError(
          err.message ||
            `Project not found with ID: ${projectId}`
        );
        setLoading(false);
      });
  }, [projectId]);

  if (loading) {
    return (
      <div data-testid="loading-details">
        Loading project details...
      </div>
    );
  }

 if (error) {
  return (
    <div data-testid="project-details-error">
      {error}
    </div>
  );
}

  return (
    <div>
      <h2>{project.title}</h2>

      <p>{project.description}</p>

      <p>
        <strong>Budget:</strong> ₹{project.minBudget} - ₹
        {project.maxBudget}
      </p>

      <p>
        <strong>Deadline:</strong> {project.deadline}
      </p>

      <p>
        <strong>Skills required:</strong>{" "}
        {project.skills.join(", ")}
      </p>

      <p>
        <strong>Client ID:</strong> {project.clientId}
      </p>

      {!showProposalForm && (
        <button
          type="button"
          onClick={() => setShowProposalForm(true)}
        >
          Submit Proposal
        </button>
      )}

      {showProposalForm && (
        <ProposalForm
          projectId={projectId}
          onCancel={() => setShowProposalForm(false)}
        />
      )}
    </div>
  );
}

export default ProjectDetails;