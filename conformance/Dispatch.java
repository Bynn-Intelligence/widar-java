// Generated from https://api.widar.com/openapi.json. Do not edit.

import com.bynn.widar.Core.RequestOptions;
import com.bynn.widar.Widar;
import java.util.List;
import java.util.Map;

final class Dispatch {
  private Dispatch() {}

  static Object call(Widar c, String op, List<String> p, Map<String, Object> params, RequestOptions o) {
    switch (op) {
      case "access_requests.create":
        if (p.size() == 0) return c.accessRequests.create(params, o);
        break;
      case "access_requests.deny":
        if (p.size() == 1) return c.accessRequests.deny(p.get(0), params, o);
        break;
      case "access_requests.get":
        if (p.size() == 1) return c.accessRequests.get(p.get(0), params, o);
        break;
      case "access_requests.grant":
        if (p.size() == 1) return c.accessRequests.grant(p.get(0), params, o);
        break;
      case "access_requests.list":
        if (p.size() == 0) return c.accessRequests.list(params, o);
        break;
      case "access_requests.request":
        if (p.size() == 1) return c.accessRequests.request(p.get(0), params, o);
        break;
      case "access_requests.revoke":
        if (p.size() == 1) return c.accessRequests.revoke(p.get(0), params, o);
        break;
      case "accreditations.apply":
        if (p.size() == 0) return c.accreditations.apply(params, o);
        break;
      case "accreditations.get":
        if (p.size() == 1) return c.accreditations.get(p.get(0), params, o);
        break;
      case "accreditations.list":
        if (p.size() == 0) return c.accreditations.list(params, o);
        break;
      case "accreditations.renew":
        if (p.size() == 1) return c.accreditations.renew(p.get(0), params, o);
        break;
      case "accreditations.reply":
        if (p.size() == 1) return c.accreditations.reply(p.get(0), params, o);
        break;
      case "accreditations.usage":
        if (p.size() == 0) return c.accreditations.usage(params, o);
        break;
      case "addons.list":
        if (p.size() == 0) return c.addons.list(params, o);
        break;
      case "agent_payments.create":
        if (p.size() == 0) return c.agentPayments.create(params, o);
        break;
      case "agent_payments.get":
        if (p.size() == 1) return c.agentPayments.get(p.get(0), params, o);
        break;
      case "agent_payments.list":
        if (p.size() == 0) return c.agentPayments.list(params, o);
        break;
      case "agent_prompts.get":
        if (p.size() == 1) return c.agentPrompts.get(p.get(0), params, o);
        break;
      case "agent_prompts.list":
        if (p.size() == 0) return c.agentPrompts.list(params, o);
        break;
      case "alert_rules.create":
        if (p.size() == 0) return c.alertRules.create(params, o);
        break;
      case "alert_rules.delete":
        if (p.size() == 1) return c.alertRules.delete(p.get(0), params, o);
        break;
      case "alert_rules.list":
        if (p.size() == 0) return c.alertRules.list(params, o);
        break;
      case "alert_rules.preview":
        if (p.size() == 1) return c.alertRules.preview(p.get(0), params, o);
        break;
      case "alert_rules.update":
        if (p.size() == 1) return c.alertRules.update(p.get(0), params, o);
        break;
      case "api_logs.get":
        if (p.size() == 1) return c.apiLogs.get(p.get(0), params, o);
        break;
      case "api_logs.list":
        if (p.size() == 0) return c.apiLogs.list(params, o);
        break;
      case "assistant_actions.confirm":
        if (p.size() == 1) return c.assistantActions.confirm(p.get(0), params, o);
        break;
      case "assistant_actions.reject":
        if (p.size() == 1) return c.assistantActions.reject(p.get(0), params, o);
        break;
      case "attestation_measurements.create":
        if (p.size() == 1) return c.attestationMeasurements.create(p.get(0), params, o);
        break;
      case "attestation_measurements.delete":
        if (p.size() == 2) return c.attestationMeasurements.delete(p.get(0), p.get(1), params, o);
        break;
      case "attestation_measurements.list":
        if (p.size() == 1) return c.attestationMeasurements.list(p.get(0), params, o);
        break;
      case "attestations.create":
        if (p.size() == 0) return c.attestations.create(params, o);
        break;
      case "badge.get":
        if (p.size() == 0) return c.badge.get(params, o);
        break;
      case "badge.status":
        if (p.size() == 1) return c.badge.status(p.get(0), params, o);
        break;
      case "badge.update":
        if (p.size() == 0) return c.badge.update(params, o);
        break;
      case "billing.get":
        if (p.size() == 0) return c.billing.get(params, o);
        break;
      case "billing_activity.list":
        if (p.size() == 0) return c.billingActivity.list(params, o);
        break;
      case "certificate_log.consistency_proof":
        if (p.size() == 0) return c.certificateLog.consistencyProof(params, o);
        break;
      case "certificate_log.get":
        if (p.size() == 1) return c.certificateLog.get(p.get(0), params, o);
        break;
      case "certificate_log.head":
        if (p.size() == 0) return c.certificateLog.head(params, o);
        break;
      case "certificate_log.inclusion_proof":
        if (p.size() == 0) return c.certificateLog.inclusionProof(params, o);
        break;
      case "certificate_log.list":
        if (p.size() == 0) return c.certificateLog.list(params, o);
        break;
      case "certificates.attestation_nonce":
        if (p.size() == 0) return c.certificates.attestationNonce(params, o);
        break;
      case "certificates.create":
        if (p.size() == 0) return c.certificates.create(params, o);
        break;
      case "certificates.download":
        if (p.size() == 1) return c.certificates.download(p.get(0), params, o);
        break;
      case "certificates.get":
        if (p.size() == 1) return c.certificates.get(p.get(0), params, o);
        break;
      case "certificates.list":
        if (p.size() == 0) return c.certificates.list(params, o);
        break;
      case "certificates.renew":
        if (p.size() == 1) return c.certificates.renew(p.get(0), params, o);
        break;
      case "certificates.revoke":
        if (p.size() == 1) return c.certificates.revoke(p.get(0), params, o);
        break;
      case "checkout_sessions.create":
        if (p.size() == 0) return c.checkoutSessions.create(params, o);
        break;
      case "classifications.create":
        if (p.size() == 0) return c.classifications.create(params, o);
        break;
      case "compliance.export":
        if (p.size() == 0) return c.compliance.export(params, o);
        break;
      case "compliance.get":
        if (p.size() == 0) return c.compliance.get(params, o);
        break;
      case "compliance_alerts.acknowledge":
        if (p.size() == 1) return c.complianceAlerts.acknowledge(p.get(0), params, o);
        break;
      case "compliance_alerts.list":
        if (p.size() == 0) return c.complianceAlerts.list(params, o);
        break;
      case "compliance_checks.get":
        if (p.size() == 1) return c.complianceChecks.get(p.get(0), params, o);
        break;
      case "compliance_checks.list":
        if (p.size() == 0) return c.complianceChecks.list(params, o);
        break;
      case "compliance_checks.run":
        if (p.size() == 1) return c.complianceChecks.run(p.get(0), params, o);
        break;
      case "compliance_checks.update":
        if (p.size() == 1) return c.complianceChecks.update(p.get(0), params, o);
        break;
      case "compliance_packs.list":
        if (p.size() == 0) return c.compliancePacks.list(params, o);
        break;
      case "compliance_packs.update":
        if (p.size() == 1) return c.compliancePacks.update(p.get(0), params, o);
        break;
      case "compliance_tasks.close":
        if (p.size() == 1) return c.complianceTasks.close(p.get(0), params, o);
        break;
      case "compliance_tasks.list":
        if (p.size() == 0) return c.complianceTasks.list(params, o);
        break;
      case "compliance_tasks.update":
        if (p.size() == 1) return c.complianceTasks.update(p.get(0), params, o);
        break;
      case "connections.disconnect":
        if (p.size() == 1) return c.connections.disconnect(p.get(0), params, o);
        break;
      case "connections.list":
        if (p.size() == 0) return c.connections.list(params, o);
        break;
      case "conversations.ask":
        if (p.size() == 0) return c.conversations.ask(params, o);
        break;
      case "conversations.delete":
        if (p.size() == 1) return c.conversations.delete(p.get(0), params, o);
        break;
      case "conversations.get":
        if (p.size() == 1) return c.conversations.get(p.get(0), params, o);
        break;
      case "conversations.list":
        if (p.size() == 0) return c.conversations.list(params, o);
        break;
      case "conversations.save":
        if (p.size() == 1) return c.conversations.save(p.get(0), params, o);
        break;
      case "credit.buy":
        if (p.size() == 0) return c.credit.buy(params, o);
        break;
      case "detection_membership.get":
        if (p.size() == 0) return c.detectionMembership.get(params, o);
        break;
      case "detection_membership.join":
        if (p.size() == 0) return c.detectionMembership.join(params, o);
        break;
      case "detection_membership.leave":
        if (p.size() == 0) return c.detectionMembership.leave(params, o);
        break;
      case "detection_membership.update":
        if (p.size() == 0) return c.detectionMembership.update(params, o);
        break;
      case "detection_settings.get":
        if (p.size() == 0) return c.detectionSettings.get(params, o);
        break;
      case "disclosure_kits.assets":
        if (p.size() == 1) return c.disclosureKits.assets(p.get(0), params, o);
        break;
      case "disclosure_kits.get":
        if (p.size() == 1) return c.disclosureKits.get(p.get(0), params, o);
        break;
      case "disclosure_kits.update":
        if (p.size() == 1) return c.disclosureKits.update(p.get(0), params, o);
        break;
      case "disclosure_labels.list":
        if (p.size() == 0) return c.disclosureLabels.list(params, o);
        break;
      case "domains.create":
        if (p.size() == 0) return c.domains.create(params, o);
        break;
      case "domains.delete":
        if (p.size() == 1) return c.domains.delete(p.get(0), params, o);
        break;
      case "domains.get":
        if (p.size() == 1) return c.domains.get(p.get(0), params, o);
        break;
      case "domains.list":
        if (p.size() == 0) return c.domains.list(params, o);
        break;
      case "domains.validate":
        if (p.size() == 1) return c.domains.validate(p.get(0), params, o);
        break;
      case "downloads.list":
        if (p.size() == 0) return c.downloads.list(params, o);
        break;
      case "enrolment_tokens.create":
        if (p.size() == 1) return c.enrolmentTokens.create(p.get(0), params, o);
        break;
      case "enrolment_tokens.list":
        if (p.size() == 0) return c.enrolmentTokens.list(params, o);
        break;
      case "enrolment_tokens.revoke":
        if (p.size() == 1) return c.enrolmentTokens.revoke(p.get(0), params, o);
        break;
      case "event_types.list":
        if (p.size() == 0) return c.eventTypes.list(params, o);
        break;
      case "events.get":
        if (p.size() == 1) return c.events.get(p.get(0), params, o);
        break;
      case "events.list":
        if (p.size() == 0) return c.events.list(params, o);
        break;
      case "events.stream":
        if (p.size() == 0) return c.events.stream(params, o);
        break;
      case "evidence_packs.compare":
        if (p.size() == 1) return c.evidencePacks.compare(p.get(0), params, o);
        break;
      case "evidence_packs.compare_versions":
        if (p.size() == 1) return c.evidencePacks.compareVersions(p.get(0), params, o);
        break;
      case "evidence_packs.download":
        if (p.size() == 1) return c.evidencePacks.download(p.get(0), params, o);
        break;
      case "evidence_packs.generate":
        if (p.size() == 1) return c.evidencePacks.generate(p.get(0), params, o);
        break;
      case "evidence_packs.get":
        if (p.size() == 1) return c.evidencePacks.get(p.get(0), params, o);
        break;
      case "evidence_packs.list":
        if (p.size() == 0) return c.evidencePacks.list(params, o);
        break;
      case "evidence_packs.list_versions":
        if (p.size() == 1) return c.evidencePacks.listVersions(p.get(0), params, o);
        break;
      case "evidence_packs.share":
        if (p.size() == 1) return c.evidencePacks.share(p.get(0), params, o);
        break;
      case "evidence_record.download":
        if (p.size() == 1) return c.evidenceRecord.download(p.get(0), params, o);
        break;
      case "evidence_record.get":
        if (p.size() == 1) return c.evidenceRecord.get(p.get(0), params, o);
        break;
      case "evidence_record.share":
        if (p.size() == 1) return c.evidenceRecord.share(p.get(0), params, o);
        break;
      case "evidence_shares.list":
        if (p.size() == 1) return c.evidenceShares.list(p.get(0), params, o);
        break;
      case "evidence_shares.open":
        if (p.size() == 1) return c.evidenceShares.open(p.get(0), params, o);
        break;
      case "evidence_shares.revoke":
        if (p.size() == 2) return c.evidenceShares.revoke(p.get(0), p.get(1), params, o);
        break;
      case "evidence_shares.view":
        if (p.size() == 1) return c.evidenceShares.view(p.get(0), params, o);
        break;
      case "external_schemes.list":
        if (p.size() == 0) return c.externalSchemes.list(params, o);
        break;
      case "external_schemes.list_public":
        if (p.size() == 0) return c.externalSchemes.listPublic(params, o);
        break;
      case "held_items.list":
        if (p.size() == 0) return c.heldItems.list(params, o);
        break;
      case "hosted_manifests.get":
        if (p.size() == 1) return c.hostedManifests.get(p.get(0), params, o);
        break;
      case "install_manifests.create":
        if (p.size() == 1) return c.installManifests.create(p.get(0), params, o);
        break;
      case "install_signatures.create":
        if (p.size() == 1) return c.installSignatures.create(p.get(0), params, o);
        break;
      case "installs.enrol":
        if (p.size() == 0) return c.installs.enrol(params, o);
        break;
      case "installs.get":
        if (p.size() == 1) return c.installs.get(p.get(0), params, o);
        break;
      case "installs.keys":
        if (p.size() == 1) return c.installs.keys(p.get(0), params, o);
        break;
      case "installs.list":
        if (p.size() == 0) return c.installs.list(params, o);
        break;
      case "installs.records":
        if (p.size() == 1) return c.installs.records(p.get(0), params, o);
        break;
      case "installs.register":
        if (p.size() == 0) return c.installs.register(params, o);
        break;
      case "installs.report":
        if (p.size() == 1) return c.installs.report(p.get(0), params, o);
        break;
      case "interop_verifications.create":
        if (p.size() == 0) return c.interopVerifications.create(params, o);
        break;
      case "invites.list":
        if (p.size() == 0) return c.invites.list(params, o);
        break;
      case "key_check.get":
        if (p.size() == 0) return c.keyCheck.get(params, o);
        break;
      case "keys.create":
        if (p.size() == 0) return c.keys.create(params, o);
        break;
      case "keys.list":
        if (p.size() == 0) return c.keys.list(params, o);
        break;
      case "keys.revoke":
        if (p.size() == 1) return c.keys.revoke(p.get(0), params, o);
        break;
      case "keys.roll":
        if (p.size() == 1) return c.keys.roll(p.get(0), params, o);
        break;
      case "keys.update":
        if (p.size() == 1) return c.keys.update(p.get(0), params, o);
        break;
      case "legal_entity.get":
        if (p.size() == 0) return c.legalEntity.get(params, o);
        break;
      case "legal_entity.submit":
        if (p.size() == 0) return c.legalEntity.submit(params, o);
        break;
      case "legal_entity.update":
        if (p.size() == 0) return c.legalEntity.update(params, o);
        break;
      case "legal_entity.withdraw":
        if (p.size() == 0) return c.legalEntity.withdraw(params, o);
        break;
      case "legal_entity_messages.reply":
        if (p.size() == 0) return c.legalEntityMessages.reply(params, o);
        break;
      case "licensees.create":
        if (p.size() == 1) return c.licensees.create(p.get(0), params, o);
        break;
      case "licensees.list":
        if (p.size() == 1) return c.licensees.list(p.get(0), params, o);
        break;
      case "manifests.create":
        if (p.size() == 0) return c.manifests.create(params, o);
        break;
      case "manifests.download":
        if (p.size() == 1) return c.manifests.download(p.get(0), params, o);
        break;
      case "manifests.get":
        if (p.size() == 1) return c.manifests.get(p.get(0), params, o);
        break;
      case "mark_records.get":
        if (p.size() == 1) return c.markRecords.get(p.get(0), params, o);
        break;
      case "mark_records.list":
        if (p.size() == 0) return c.markRecords.list(params, o);
        break;
      case "marking.export":
        if (p.size() == 0) return c.marking.export(params, o);
        break;
      case "marking_batches.create":
        if (p.size() == 0) return c.markingBatches.create(params, o);
        break;
      case "marking_batches.download":
        if (p.size() == 1) return c.markingBatches.download(p.get(0), params, o);
        break;
      case "marking_batches.get":
        if (p.size() == 1) return c.markingBatches.get(p.get(0), params, o);
        break;
      case "marking_batches.list":
        if (p.size() == 0) return c.markingBatches.list(params, o);
        break;
      case "marking_failures.get":
        if (p.size() == 1) return c.markingFailures.get(p.get(0), params, o);
        break;
      case "marking_failures.list":
        if (p.size() == 0) return c.markingFailures.list(params, o);
        break;
      case "marking_failures.resolve":
        if (p.size() == 1) return c.markingFailures.resolve(p.get(0), params, o);
        break;
      case "marking_stats.get":
        if (p.size() == 0) return c.markingStats.get(params, o);
        break;
      case "markings.create":
        if (p.size() == 0) return c.markings.create(params, o);
        break;
      case "mcp_server.get":
        if (p.size() == 0) return c.mcpServer.get(params, o);
        break;
      case "member_listing.get":
        if (p.size() == 0) return c.memberListing.get(params, o);
        break;
      case "member_listing.publish":
        if (p.size() == 0) return c.memberListing.publish(params, o);
        break;
      case "member_listing.submit":
        if (p.size() == 0) return c.memberListing.submit(params, o);
        break;
      case "member_listing.unpublish":
        if (p.size() == 0) return c.memberListing.unpublish(params, o);
        break;
      case "member_listing.update":
        if (p.size() == 0) return c.memberListing.update(params, o);
        break;
      case "member_listing.withdraw":
        if (p.size() == 0) return c.memberListing.withdraw(params, o);
        break;
      case "member_sign_ins.list":
        if (p.size() == 0) return c.memberSignIns.list(params, o);
        break;
      case "members.get":
        if (p.size() == 1) return c.members.get(p.get(0), params, o);
        break;
      case "members.list":
        if (p.size() == 0) return c.members.list(params, o);
        break;
      case "overview.get":
        if (p.size() == 0) return c.overview.get(params, o);
        break;
      case "partner_brand.get":
        if (p.size() == 0) return c.partnerBrand.get(params, o);
        break;
      case "partner_brand.update":
        if (p.size() == 0) return c.partnerBrand.update(params, o);
        break;
      case "partner_revenue_share.get":
        if (p.size() == 0) return c.partnerRevenueShare.get(params, o);
        break;
      case "partner_revenue_share.statement":
        if (p.size() == 1) return c.partnerRevenueShare.statement(p.get(0), params, o);
        break;
      case "partner_workspaces.create":
        if (p.size() == 0) return c.partnerWorkspaces.create(params, o);
        break;
      case "partner_workspaces.get":
        if (p.size() == 1) return c.partnerWorkspaces.get(p.get(0), params, o);
        break;
      case "partner_workspaces.list":
        if (p.size() == 0) return c.partnerWorkspaces.list(params, o);
        break;
      case "partner_workspaces.resume":
        if (p.size() == 1) return c.partnerWorkspaces.resume(p.get(0), params, o);
        break;
      case "partner_workspaces.suspend":
        if (p.size() == 1) return c.partnerWorkspaces.suspend(p.get(0), params, o);
        break;
      case "plan.change":
        if (p.size() == 0) return c.plan.change(params, o);
        break;
      case "plan.preview":
        if (p.size() == 0) return c.plan.preview(params, o);
        break;
      case "plans.list":
        if (p.size() == 0) return c.plans.list(params, o);
        break;
      case "plugin_keys.create":
        if (p.size() == 0) return c.pluginKeys.create(params, o);
        break;
      case "plugin_keys.list":
        if (p.size() == 0) return c.pluginKeys.list(params, o);
        break;
      case "plugin_keys.revoke":
        if (p.size() == 1) return c.pluginKeys.revoke(p.get(0), params, o);
        break;
      case "plugin_keys.roll":
        if (p.size() == 1) return c.pluginKeys.roll(p.get(0), params, o);
        break;
      case "policies.compare":
        if (p.size() == 1) return c.policies.compare(p.get(0), params, o);
        break;
      case "policies.create":
        if (p.size() == 1) return c.policies.create(p.get(0), params, o);
        break;
      case "policies.discard":
        if (p.size() == 1) return c.policies.discard(p.get(0), params, o);
        break;
      case "policies.get":
        if (p.size() == 1) return c.policies.get(p.get(0), params, o);
        break;
      case "policies.list":
        if (p.size() == 1) return c.policies.list(p.get(0), params, o);
        break;
      case "policies.publish":
        if (p.size() == 1) return c.policies.publish(p.get(0), params, o);
        break;
      case "policies.update":
        if (p.size() == 1) return c.policies.update(p.get(0), params, o);
        break;
      case "public_verifications.create":
        if (p.size() == 0) return c.publicVerifications.create(params, o);
        break;
      case "public_verifications.feedback":
        if (p.size() == 1) return c.publicVerifications.feedback(p.get(0), params, o);
        break;
      case "public_verifications.result":
        if (p.size() == 1) return c.publicVerifications.result(p.get(0), params, o);
        break;
      case "public_verify_pages.get":
        if (p.size() == 1) return c.publicVerifyPages.get(p.get(0), params, o);
        break;
      case "realtime.create_token":
        if (p.size() == 0) return c.realtime.createToken(params, o);
        break;
      case "receipts.download":
        if (p.size() == 1) return c.receipts.download(p.get(0), params, o);
        break;
      case "receipts.get":
        if (p.size() == 1) return c.receipts.get(p.get(0), params, o);
        break;
      case "receipts.list":
        if (p.size() == 0) return c.receipts.list(params, o);
        break;
      case "recover.algorithms":
        if (p.size() == 0) return c.recover.algorithms(params, o);
        break;
      case "recover.by_binding":
        if (p.size() == 0) return c.recover.byBinding(params, o);
        break;
      case "recover.by_binding_query":
        if (p.size() == 0) return c.recover.byBindingQuery(params, o);
        break;
      case "recover.by_content":
        if (p.size() == 0) return c.recover.byContent(params, o);
        break;
      case "recover.manifest":
        if (p.size() == 1) return c.recover.manifest(p.get(0), params, o);
        break;
      case "renewal_agents.list":
        if (p.size() == 0) return c.renewalAgents.list(params, o);
        break;
      case "route_reports.create":
        if (p.size() == 1) return c.routeReports.create(p.get(0), params, o);
        break;
      case "routes.capability_record":
        if (p.size() == 1) return c.routes.capabilityRecord(p.get(0), params, o);
        break;
      case "routes.create":
        if (p.size() == 0) return c.routes.create(params, o);
        break;
      case "routes.delete":
        if (p.size() == 1) return c.routes.delete(p.get(0), params, o);
        break;
      case "routes.eligible":
        if (p.size() == 0) return c.routes.eligible(params, o);
        break;
      case "routes.export":
        if (p.size() == 0) return c.routes.export(params, o);
        break;
      case "routes.get":
        if (p.size() == 1) return c.routes.get(p.get(0), params, o);
        break;
      case "routes.import":
        if (p.size() == 0) return c.routes.import_(params, o);
        break;
      case "routes.list":
        if (p.size() == 0) return c.routes.list(params, o);
        break;
      case "routes.update":
        if (p.size() == 1) return c.routes.update(p.get(0), params, o);
        break;
      case "routes.verify":
        if (p.size() == 1) return c.routes.verify(p.get(0), params, o);
        break;
      case "sales_meetings.list":
        if (p.size() == 0) return c.salesMeetings.list(params, o);
        break;
      case "sales_meetings.slots":
        if (p.size() == 0) return c.salesMeetings.slots(params, o);
        break;
      case "search.query":
        if (p.size() == 0) return c.search.query(params, o);
        break;
      case "settings_certificates.get":
        if (p.size() == 0) return c.settingsCertificates.get(params, o);
        break;
      case "settings_certificates.update":
        if (p.size() == 0) return c.settingsCertificates.update(params, o);
        break;
      case "settings_classify.get":
        if (p.size() == 0) return c.settingsClassify.get(params, o);
        break;
      case "settings_classify.update":
        if (p.size() == 0) return c.settingsClassify.update(params, o);
        break;
      case "settings_data.get":
        if (p.size() == 0) return c.settingsData.get(params, o);
        break;
      case "settings_disclose.get":
        if (p.size() == 0) return c.settingsDisclose.get(params, o);
        break;
      case "settings_disclose.update":
        if (p.size() == 0) return c.settingsDisclose.update(params, o);
        break;
      case "settings_documents.get":
        if (p.size() == 0) return c.settingsDocuments.get(params, o);
        break;
      case "settings_documents.update":
        if (p.size() == 0) return c.settingsDocuments.update(params, o);
        break;
      case "settings_general.get":
        if (p.size() == 0) return c.settingsGeneral.get(params, o);
        break;
      case "settings_marking.get":
        if (p.size() == 0) return c.settingsMarking.get(params, o);
        break;
      case "settings_marking.update":
        if (p.size() == 0) return c.settingsMarking.update(params, o);
        break;
      case "settings_notifications.get":
        if (p.size() == 0) return c.settingsNotifications.get(params, o);
        break;
      case "settings_notifications.update":
        if (p.size() == 0) return c.settingsNotifications.update(params, o);
        break;
      case "settings_security.get":
        if (p.size() == 0) return c.settingsSecurity.get(params, o);
        break;
      case "settings_security.test":
        if (p.size() == 0) return c.settingsSecurity.test(params, o);
        break;
      case "settings_security.update":
        if (p.size() == 0) return c.settingsSecurity.update(params, o);
        break;
      case "settings_uses.get":
        if (p.size() == 0) return c.settingsUses.get(params, o);
        break;
      case "settings_uses.update":
        if (p.size() == 0) return c.settingsUses.update(params, o);
        break;
      case "settings_verify_pages.get":
        if (p.size() == 0) return c.settingsVerifyPages.get(params, o);
        break;
      case "settings_verify_pages.update":
        if (p.size() == 0) return c.settingsVerifyPages.update(params, o);
        break;
      case "setup.update":
        if (p.size() == 0) return c.setup.update(params, o);
        break;
      case "setup_steps.dismiss":
        if (p.size() == 1) return c.setupSteps.dismiss(p.get(0), params, o);
        break;
      case "setup_steps.restore":
        if (p.size() == 1) return c.setupSteps.restore(p.get(0), params, o);
        break;
      case "shared_results.get":
        if (p.size() == 1) return c.sharedResults.get(p.get(0), params, o);
        break;
      case "signatures.create":
        if (p.size() == 0) return c.signatures.create(params, o);
        break;
      case "signed_documents.get":
        if (p.size() == 1) return c.signedDocuments.get(p.get(0), params, o);
        break;
      case "signing_log.export":
        if (p.size() == 0) return c.signingLog.export(params, o);
        break;
      case "signing_log.list":
        if (p.size() == 0) return c.signingLog.list(params, o);
        break;
      case "signups.create":
        if (p.size() == 0) return c.signups.create(params, o);
        break;
      case "signups.verify":
        if (p.size() == 1) return c.signups.verify(p.get(0), params, o);
        break;
      case "sso.discover":
        if (p.size() == 0) return c.sso.discover(params, o);
        break;
      case "sso.start":
        if (p.size() == 0) return c.sso.start(params, o);
        break;
      case "sso_sign_ins.list":
        if (p.size() == 0) return c.ssoSignIns.list(params, o);
        break;
      case "support_tickets.create":
        if (p.size() == 0) return c.supportTickets.create(params, o);
        break;
      case "support_tickets.list":
        if (p.size() == 0) return c.supportTickets.list(params, o);
        break;
      case "systems.create":
        if (p.size() == 0) return c.systems.create(params, o);
        break;
      case "systems.get":
        if (p.size() == 1) return c.systems.get(p.get(0), params, o);
        break;
      case "systems.list":
        if (p.size() == 0) return c.systems.list(params, o);
        break;
      case "systems.retire":
        if (p.size() == 1) return c.systems.retire(p.get(0), params, o);
        break;
      case "systems.submit_validation":
        if (p.size() == 1) return c.systems.submitValidation(p.get(0), params, o);
        break;
      case "systems.update":
        if (p.size() == 1) return c.systems.update(p.get(0), params, o);
        break;
      case "test_runs.create":
        if (p.size() == 1) return c.testRuns.create(p.get(0), params, o);
        break;
      case "test_runs.get":
        if (p.size() == 1) return c.testRuns.get(p.get(0), params, o);
        break;
      case "test_runs.list":
        if (p.size() == 1) return c.testRuns.list(p.get(0), params, o);
        break;
      case "test_triggers.create":
        if (p.size() == 0) return c.testTriggers.create(params, o);
        break;
      case "timestamp_authority.get":
        if (p.size() == 0) return c.timestampAuthority.get(params, o);
        break;
      case "timestamps.create":
        if (p.size() == 0) return c.timestamps.create(params, o);
        break;
      case "timestamps.get":
        if (p.size() == 1) return c.timestamps.get(p.get(0), params, o);
        break;
      case "timestamps.list":
        if (p.size() == 0) return c.timestamps.list(params, o);
        break;
      case "timestamps.token":
        if (p.size() == 1) return c.timestamps.token(p.get(0), params, o);
        break;
      case "timestamps.verify":
        if (p.size() == 0) return c.timestamps.verify(params, o);
        break;
      case "trust_page.get":
        if (p.size() == 0) return c.trustPage.get(params, o);
        break;
      case "trust_page.publish":
        if (p.size() == 0) return c.trustPage.publish(params, o);
        break;
      case "trust_page.unpublish":
        if (p.size() == 0) return c.trustPage.unpublish(params, o);
        break;
      case "trust_page.update":
        if (p.size() == 0) return c.trustPage.update(params, o);
        break;
      case "trust_pages.get":
        if (p.size() == 1) return c.trustPages.get(p.get(0), params, o);
        break;
      case "tsa_certificates.list":
        if (p.size() == 0) return c.tsaCertificates.list(params, o);
        break;
      case "tsa_credentials.create":
        if (p.size() == 0) return c.tsaCredentials.create(params, o);
        break;
      case "tsa_credentials.list":
        if (p.size() == 0) return c.tsaCredentials.list(params, o);
        break;
      case "tsa_credentials.revoke":
        if (p.size() == 1) return c.tsaCredentials.revoke(p.get(0), params, o);
        break;
      case "upgrade_requests.list":
        if (p.size() == 0) return c.upgradeRequests.list(params, o);
        break;
      case "uploads.create":
        if (p.size() == 0) return c.uploads.create(params, o);
        break;
      case "uploads.get":
        if (p.size() == 1) return c.uploads.get(p.get(0), params, o);
        break;
      case "usage.get":
        if (p.size() == 0) return c.usage.get(params, o);
        break;
      case "verifications.create":
        if (p.size() == 0) return c.verifications.create(params, o);
        break;
      case "verifications.export":
        if (p.size() == 0) return c.verifications.export(params, o);
        break;
      case "verifications.get":
        if (p.size() == 1) return c.verifications.get(p.get(0), params, o);
        break;
      case "verifications.list":
        if (p.size() == 0) return c.verifications.list(params, o);
        break;
      case "verifications.result":
        if (p.size() == 1) return c.verifications.result(p.get(0), params, o);
        break;
      case "verifications.share":
        if (p.size() == 1) return c.verifications.share(p.get(0), params, o);
        break;
      case "verifications.unshare":
        if (p.size() == 1) return c.verifications.unshare(p.get(0), params, o);
        break;
      case "verifications.update":
        if (p.size() == 1) return c.verifications.update(p.get(0), params, o);
        break;
      case "verify_page_feedback.list":
        if (p.size() == 1) return c.verifyPageFeedback.list(p.get(0), params, o);
        break;
      case "verify_page_feedback.review":
        if (p.size() == 2) return c.verifyPageFeedback.review(p.get(0), p.get(1), params, o);
        break;
      case "verify_pages.check":
        if (p.size() == 1) return c.verifyPages.check(p.get(0), params, o);
        break;
      case "verify_pages.create":
        if (p.size() == 0) return c.verifyPages.create(params, o);
        break;
      case "verify_pages.get":
        if (p.size() == 1) return c.verifyPages.get(p.get(0), params, o);
        break;
      case "verify_pages.list":
        if (p.size() == 0) return c.verifyPages.list(params, o);
        break;
      case "verify_pages.publish":
        if (p.size() == 1) return c.verifyPages.publish(p.get(0), params, o);
        break;
      case "verify_pages.unpublish":
        if (p.size() == 1) return c.verifyPages.unpublish(p.get(0), params, o);
        break;
      case "verify_pages.update":
        if (p.size() == 1) return c.verifyPages.update(p.get(0), params, o);
        break;
      case "watermark_keys.get":
        if (p.size() == 1) return c.watermarkKeys.get(p.get(0), params, o);
        break;
      case "watermark_keys.import":
        if (p.size() == 0) return c.watermarkKeys.import_(params, o);
        break;
      case "watermark_keys.import_registered":
        if (p.size() == 1) return c.watermarkKeys.importRegistered(p.get(0), params, o);
        break;
      case "watermark_keys.list":
        if (p.size() == 1) return c.watermarkKeys.list(p.get(0), params, o);
        break;
      case "watermark_keys.list_imported":
        if (p.size() == 0) return c.watermarkKeys.listImported(params, o);
        break;
      case "watermark_keys.register":
        if (p.size() == 0) return c.watermarkKeys.register(params, o);
        break;
      case "watermark_keys.reply":
        if (p.size() == 1) return c.watermarkKeys.reply(p.get(0), params, o);
        break;
      case "watermark_keys.rotate":
        if (p.size() == 1) return c.watermarkKeys.rotate(p.get(0), params, o);
        break;
      case "watermark_keys.send_material":
        if (p.size() == 1) return c.watermarkKeys.sendMaterial(p.get(0), params, o);
        break;
      case "watermark_keys.withdraw":
        if (p.size() == 1) return c.watermarkKeys.withdraw(p.get(0), params, o);
        break;
      case "webhook_deliveries.get":
        if (p.size() == 1) return c.webhookDeliveries.get(p.get(0), params, o);
        break;
      case "webhook_deliveries.list":
        if (p.size() == 0) return c.webhookDeliveries.list(params, o);
        break;
      case "webhook_deliveries.resend":
        if (p.size() == 1) return c.webhookDeliveries.resend(p.get(0), params, o);
        break;
      case "webhook_inbox.clear":
        if (p.size() == 0) return c.webhookInbox.clear(params, o);
        break;
      case "webhook_inbox.get":
        if (p.size() == 0) return c.webhookInbox.get(params, o);
        break;
      case "webhooks.create":
        if (p.size() == 0) return c.webhooks.create(params, o);
        break;
      case "webhooks.delete":
        if (p.size() == 1) return c.webhooks.delete(p.get(0), params, o);
        break;
      case "webhooks.get":
        if (p.size() == 1) return c.webhooks.get(p.get(0), params, o);
        break;
      case "webhooks.health":
        if (p.size() == 0) return c.webhooks.health(params, o);
        break;
      case "webhooks.list":
        if (p.size() == 0) return c.webhooks.list(params, o);
        break;
      case "webhooks.public_key":
        if (p.size() == 0) return c.webhooks.publicKey(params, o);
        break;
      case "webhooks.recover":
        if (p.size() == 1) return c.webhooks.recover(p.get(0), params, o);
        break;
      case "webhooks.roll_secret":
        if (p.size() == 1) return c.webhooks.rollSecret(p.get(0), params, o);
        break;
      case "webhooks.test":
        if (p.size() == 1) return c.webhooks.test(p.get(0), params, o);
        break;
      case "webhooks.update":
        if (p.size() == 1) return c.webhooks.update(p.get(0), params, o);
        break;
      case "workspace.get":
        if (p.size() == 0) return c.workspace.get(params, o);
        break;
      case "workspace_members.list":
        if (p.size() == 0) return c.workspaceMembers.list(params, o);
        break;
      default:
        break;
    }
    return c.request(op, p, params, o);
  }
}
