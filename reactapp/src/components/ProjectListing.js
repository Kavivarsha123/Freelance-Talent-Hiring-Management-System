import React, { useEffect, useState } from "react";

function ProjectListing({ onViewDetails }) {
  const [projects, setProjects] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    fetch("http://localhost:8080/api/projects")
      .then(async (response) => {
        if (!response.ok) {
          const data = await response.json().catch(() => ({}));
          throw new Error(
            data.message || "Failed to retrieve projects"
          );
        }

        return response.json();
      })
      .then((data) => {
        setProjects(data);
        setLoading(false);
      })
      .catch((err) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  if (loading) {
    return <p>Loading projects...</p>;
  }

if (error) {
  return (
    <p data-testid="project-listing-error">
      {error}
    </p>
  );
}

  if (projects.length === 0) {
    return <p>No projects available</p>;
  }

  return (
    <div>
      <h2>Available Projects</h2>

      {projects.map((project) => (
        <div key={project.id}>
          <h3>{project.title}</h3>

          <p>{project.description}</p>

          <p>
            <strong>Budget:</strong> ₹{project.minBudget} - ₹
            {project.maxBudget}
          </p>

          <p>
            <strong>Deadline:</strong> {project.deadline}
          </p>

          <p>
            <strong>Skills:</strong>{" "}
            {project.skills.join(", ")}
          </p>

          <button
            type="button"
            onClick={() =>
              onViewDetails && onViewDetails(project.id)
            }
          >
            View Details
          </button>
        </div>
      ))}
    </div>
  );
}

export default ProjectListing;