import React, { useState } from "react";

function ProposalForm({ projectId, onCancel }) {
  const [bidAmount, setBidAmount] = useState("");
  const [proposalText, setProposalText] = useState("");
  const [estimatedDays, setEstimatedDays] = useState("");

  const [submitting, setSubmitting] = useState(false);
  const [success, setSuccess] = useState("");
  const [submitError, setSubmitError] = useState("");

  const isValid =
    Number(bidAmount) > 0 &&
    proposalText.trim().length >= 50 &&
    Number(estimatedDays) > 0;

  const handleSubmit = async (event) => {
    event.preventDefault();

    if (!isValid) {
      return;
    }

    setSubmitting(true);
    setSubmitError("");
    setSuccess("");

    try {
      const response = await fetch(
        "http://localhost:8080/api/proposals",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            projectId: Number(projectId),
            bidAmount: Number(bidAmount),
            proposalText: proposalText.trim(),
            estimatedDays: Number(estimatedDays),
          }),
        }
      );

      const data = await response.json().catch(() => ({}));

      if (!response.ok) {
        throw new Error(
          data.message || "Failed to submit proposal"
        );
      }

      setSuccess(
        "Your proposal has been submitted successfully"
      );
    } catch (error) {
      setSubmitError(error.message);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div>
      <h3>Submit Proposal</h3>

      <form onSubmit={handleSubmit}>
        <label htmlFor="bid-input">Bid amount</label>

        <input
          id="bid-input"
          data-testid="bid-input"
          type="number"
          value={bidAmount}
          onChange={(e) => setBidAmount(e.target.value)}
        />

        <label htmlFor="proposal-textarea">
          Proposal text
        </label>



        <textarea
          id="proposal-textarea"
          data-testid="proposal-textarea"
          value={proposalText}
          onChange={(e) => setProposalText(e.target.value)}
        />

        <label htmlFor="days-input">
          Estimated days
        </label>

        <input
          id="days-input"
          data-testid="days-input"
          type="number"
          value={estimatedDays}
          onChange={(e) => setEstimatedDays(e.target.value)}
        />

        <button
          type="submit"
          data-testid="submit-btn"
          disabled={!isValid || submitting}
        >
          {submitting ? "Submitting..." : "Submit Proposal"}
        </button>

        <button
          type="button"
          onClick={onCancel}
        >
          Cancel Proposal
        </button>

        {success && <p>{success}</p>}

        {submitError && (
          <p data-testid="submit-error">
            {submitError}
          </p>
        )}
      </form>
    </div>
  );
}

export default ProposalForm;