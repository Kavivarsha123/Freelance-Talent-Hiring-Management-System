import React, { useState } from "react";
import ProjectListing from "./components/ProjectListing";
import ProjectDetails from "./components/ProjectDetails";

function App() {
  const [selectedProjectId, setSelectedProjectId] =
    useState(null);

  return (
    <div>
      <h1>Freelancer Hiring Platform</h1>

      {selectedProjectId ? (
        <ProjectDetails
          projectId={selectedProjectId}
          onBack={() => setSelectedProjectId(null)}
        />
      ) : (
        <ProjectListing
          onViewDetails={(id) => setSelectedProjectId(id)}
        />
      )}
    </div>
  );
}

export default App;