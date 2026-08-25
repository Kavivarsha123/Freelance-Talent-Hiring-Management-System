const API_BASE_URL = "http://localhost:8080/api";

export const getProjects = () =>
  fetch(`${API_BASE_URL}/projects`);

export const getProjectById = (id) =>
  fetch(`${API_BASE_URL}/projects/${id}`);

export const submitProposal = (proposal) =>
  fetch(`${API_BASE_URL}/proposals`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(proposal),
  });

export default {
  getProjects,
  getProjectById,
  submitProposal,
};