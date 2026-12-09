// Generated from https://api.widar.com/openapi.json. Do not edit.

package com.bynn.widar;

import java.util.Arrays;
import java.util.Map;

/** The resources, one field each, over the core. */
public abstract class Api extends Core {
  public final AccessRequests accessRequests;
  public final Accreditations accreditations;
  public final Addons addons;
  public final AgentPayments agentPayments;
  public final AgentPrompts agentPrompts;
  public final AlertRules alertRules;
  public final ApiLogs apiLogs;
  public final AssistantActions assistantActions;
  public final AttestationMeasurements attestationMeasurements;
  public final Attestations attestations;
  public final Badge badge;
  public final Billing billing;
  public final BillingActivity billingActivity;
  public final CertificateLog certificateLog;
  public final Certificates certificates;
  public final CheckoutSessions checkoutSessions;
  public final Classifications classifications;
  public final Compliance compliance;
  public final ComplianceAlerts complianceAlerts;
  public final ComplianceChecks complianceChecks;
  public final CompliancePacks compliancePacks;
  public final ComplianceTasks complianceTasks;
  public final Connections connections;
  public final Conversations conversations;
  public final Credit credit;
  public final DetectionMembership detectionMembership;
  public final DetectionSettings detectionSettings;
  public final DisclosureKits disclosureKits;
  public final DisclosureLabels disclosureLabels;
  public final Domains domains;
  public final Downloads downloads;
  public final EnrolmentTokens enrolmentTokens;
  public final EventTypes eventTypes;
  public final Events events;
  public final EvidencePacks evidencePacks;
  public final EvidenceRecord evidenceRecord;
  public final EvidenceShares evidenceShares;
  public final ExternalSchemes externalSchemes;
  public final HeldItems heldItems;
  public final HostedManifests hostedManifests;
  public final InstallManifests installManifests;
  public final InstallSignatures installSignatures;
  public final Installs installs;
  public final InteropVerifications interopVerifications;
  public final Invites invites;
  public final KeyCheck keyCheck;
  public final Keys keys;
  public final LegalEntity legalEntity;
  public final LegalEntityMessages legalEntityMessages;
  public final Licensees licensees;
  public final Manifests manifests;
  public final MarkRecords markRecords;
  public final Marking marking;
  public final MarkingBatches markingBatches;
  public final MarkingFailures markingFailures;
  public final MarkingStats markingStats;
  public final Markings markings;
  public final McpServer mcpServer;
  public final MemberListing memberListing;
  public final MemberSignIns memberSignIns;
  public final Members members;
  public final Overview overview;
  public final PartnerBrand partnerBrand;
  public final PartnerRevenueShare partnerRevenueShare;
  public final PartnerWorkspaces partnerWorkspaces;
  public final Plan plan;
  public final Plans plans;
  public final PluginKeys pluginKeys;
  public final Policies policies;
  public final PublicVerifications publicVerifications;
  public final PublicVerifyPages publicVerifyPages;
  public final Realtime realtime;
  public final Receipts receipts;
  public final Recover recover;
  public final RenewalAgents renewalAgents;
  public final RouteReports routeReports;
  public final Routes routes;
  public final SalesMeetings salesMeetings;
  public final Search search;
  public final SettingsCertificates settingsCertificates;
  public final SettingsClassify settingsClassify;
  public final SettingsData settingsData;
  public final SettingsDisclose settingsDisclose;
  public final SettingsDocuments settingsDocuments;
  public final SettingsGeneral settingsGeneral;
  public final SettingsMarking settingsMarking;
  public final SettingsNotifications settingsNotifications;
  public final SettingsSecurity settingsSecurity;
  public final SettingsUses settingsUses;
  public final SettingsVerifyPages settingsVerifyPages;
  public final Setup setup;
  public final SetupSteps setupSteps;
  public final SharedResults sharedResults;
  public final Signatures signatures;
  public final SignedDocuments signedDocuments;
  public final SigningLog signingLog;
  public final Signups signups;
  public final Sso sso;
  public final SsoSignIns ssoSignIns;
  public final SupportTickets supportTickets;
  public final Systems systems;
  public final TestRuns testRuns;
  public final TestTriggers testTriggers;
  public final TimestampAuthority timestampAuthority;
  public final Timestamps timestamps;
  public final TrustPage trustPage;
  public final TrustPages trustPages;
  public final TsaCertificates tsaCertificates;
  public final TsaCredentials tsaCredentials;
  public final UpgradeRequests upgradeRequests;
  public final Uploads uploads;
  public final Usage usage;
  public final Verifications verifications;
  public final VerifyPageFeedback verifyPageFeedback;
  public final VerifyPages verifyPages;
  public final WatermarkKeys watermarkKeys;
  public final WebhookDeliveries webhookDeliveries;
  public final WebhookInbox webhookInbox;
  public final Webhooks webhooks;
  public final Workspace workspace;
  public final WorkspaceMembers workspaceMembers;

  protected Api(Builder b) {
    super(b);
    accessRequests = new AccessRequests(this);
    accreditations = new Accreditations(this);
    addons = new Addons(this);
    agentPayments = new AgentPayments(this);
    agentPrompts = new AgentPrompts(this);
    alertRules = new AlertRules(this);
    apiLogs = new ApiLogs(this);
    assistantActions = new AssistantActions(this);
    attestationMeasurements = new AttestationMeasurements(this);
    attestations = new Attestations(this);
    badge = new Badge(this);
    billing = new Billing(this);
    billingActivity = new BillingActivity(this);
    certificateLog = new CertificateLog(this);
    certificates = new Certificates(this);
    checkoutSessions = new CheckoutSessions(this);
    classifications = new Classifications(this);
    compliance = new Compliance(this);
    complianceAlerts = new ComplianceAlerts(this);
    complianceChecks = new ComplianceChecks(this);
    compliancePacks = new CompliancePacks(this);
    complianceTasks = new ComplianceTasks(this);
    connections = new Connections(this);
    conversations = new Conversations(this);
    credit = new Credit(this);
    detectionMembership = new DetectionMembership(this);
    detectionSettings = new DetectionSettings(this);
    disclosureKits = new DisclosureKits(this);
    disclosureLabels = new DisclosureLabels(this);
    domains = new Domains(this);
    downloads = new Downloads(this);
    enrolmentTokens = new EnrolmentTokens(this);
    eventTypes = new EventTypes(this);
    events = new Events(this);
    evidencePacks = new EvidencePacks(this);
    evidenceRecord = new EvidenceRecord(this);
    evidenceShares = new EvidenceShares(this);
    externalSchemes = new ExternalSchemes(this);
    heldItems = new HeldItems(this);
    hostedManifests = new HostedManifests(this);
    installManifests = new InstallManifests(this);
    installSignatures = new InstallSignatures(this);
    installs = new Installs(this);
    interopVerifications = new InteropVerifications(this);
    invites = new Invites(this);
    keyCheck = new KeyCheck(this);
    keys = new Keys(this);
    legalEntity = new LegalEntity(this);
    legalEntityMessages = new LegalEntityMessages(this);
    licensees = new Licensees(this);
    manifests = new Manifests(this);
    markRecords = new MarkRecords(this);
    marking = new Marking(this);
    markingBatches = new MarkingBatches(this);
    markingFailures = new MarkingFailures(this);
    markingStats = new MarkingStats(this);
    markings = new Markings(this);
    mcpServer = new McpServer(this);
    memberListing = new MemberListing(this);
    memberSignIns = new MemberSignIns(this);
    members = new Members(this);
    overview = new Overview(this);
    partnerBrand = new PartnerBrand(this);
    partnerRevenueShare = new PartnerRevenueShare(this);
    partnerWorkspaces = new PartnerWorkspaces(this);
    plan = new Plan(this);
    plans = new Plans(this);
    pluginKeys = new PluginKeys(this);
    policies = new Policies(this);
    publicVerifications = new PublicVerifications(this);
    publicVerifyPages = new PublicVerifyPages(this);
    realtime = new Realtime(this);
    receipts = new Receipts(this);
    recover = new Recover(this);
    renewalAgents = new RenewalAgents(this);
    routeReports = new RouteReports(this);
    routes = new Routes(this);
    salesMeetings = new SalesMeetings(this);
    search = new Search(this);
    settingsCertificates = new SettingsCertificates(this);
    settingsClassify = new SettingsClassify(this);
    settingsData = new SettingsData(this);
    settingsDisclose = new SettingsDisclose(this);
    settingsDocuments = new SettingsDocuments(this);
    settingsGeneral = new SettingsGeneral(this);
    settingsMarking = new SettingsMarking(this);
    settingsNotifications = new SettingsNotifications(this);
    settingsSecurity = new SettingsSecurity(this);
    settingsUses = new SettingsUses(this);
    settingsVerifyPages = new SettingsVerifyPages(this);
    setup = new Setup(this);
    setupSteps = new SetupSteps(this);
    sharedResults = new SharedResults(this);
    signatures = new Signatures(this);
    signedDocuments = new SignedDocuments(this);
    signingLog = new SigningLog(this);
    signups = new Signups(this);
    sso = new Sso(this);
    ssoSignIns = new SsoSignIns(this);
    supportTickets = new SupportTickets(this);
    systems = new Systems(this);
    testRuns = new TestRuns(this);
    testTriggers = new TestTriggers(this);
    timestampAuthority = new TimestampAuthority(this);
    timestamps = new Timestamps(this);
    trustPage = new TrustPage(this);
    trustPages = new TrustPages(this);
    tsaCertificates = new TsaCertificates(this);
    tsaCredentials = new TsaCredentials(this);
    upgradeRequests = new UpgradeRequests(this);
    uploads = new Uploads(this);
    usage = new Usage(this);
    verifications = new Verifications(this);
    verifyPageFeedback = new VerifyPageFeedback(this);
    verifyPages = new VerifyPages(this);
    watermarkKeys = new WatermarkKeys(this);
    webhookDeliveries = new WebhookDeliveries(this);
    webhookInbox = new WebhookInbox(this);
    webhooks = new Webhooks(this);
    workspace = new Workspace(this);
    workspaceMembers = new WorkspaceMembers(this);
  }

  /** The `access_requests` operations. */
  public static final class AccessRequests {
    private final Core core;

    AccessRequests(Core core) {
      this.core = core;
    }

    /** Ask for trust page documents: POST /v1/access_requests, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.create", Arrays.asList(), params, options);
    }

    /** Deny an access request: POST /v1/access_requests/{access_request_id}/deny, params in the body. */
    public Object deny(String accessRequestId) {
      return deny(accessRequestId, null, null);
    }

    public Object deny(String accessRequestId, Map<String, ?> params) {
      return deny(accessRequestId, params, null);
    }

    public Object deny(String accessRequestId, Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.deny", Arrays.asList(accessRequestId), params, options);
    }

    /** Get an access request: GET /v1/access_requests/{access_request_id}, params in the query. */
    public Object get(String accessRequestId) {
      return get(accessRequestId, null, null);
    }

    public Object get(String accessRequestId, Map<String, ?> params) {
      return get(accessRequestId, params, null);
    }

    public Object get(String accessRequestId, Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.get", Arrays.asList(accessRequestId), params, options);
    }

    /** Grant an access request: POST /v1/access_requests/{access_request_id}/grant, params in the body. */
    public Object grant(String accessRequestId) {
      return grant(accessRequestId, null, null);
    }

    public Object grant(String accessRequestId, Map<String, ?> params) {
      return grant(accessRequestId, params, null);
    }

    public Object grant(String accessRequestId, Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.grant", Arrays.asList(accessRequestId), params, options);
    }

    /** List access requests: GET /v1/access_requests, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.list", Arrays.asList(), params, options);
    }

    /** Request trust page documents: POST /v1/public/trust_pages/{slug}/access_requests, params in the body. */
    public Object request(String slug) {
      return request(slug, null, null);
    }

    public Object request(String slug, Map<String, ?> params) {
      return request(slug, params, null);
    }

    public Object request(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.request", Arrays.asList(slug), params, options);
    }

    /** Revoke a grant: POST /v1/access_requests/{access_request_id}/revoke, params in the body. */
    public Object revoke(String accessRequestId) {
      return revoke(accessRequestId, null, null);
    }

    public Object revoke(String accessRequestId, Map<String, ?> params) {
      return revoke(accessRequestId, params, null);
    }

    public Object revoke(String accessRequestId, Map<String, ?> params, RequestOptions options) {
      return core.request("access_requests.revoke", Arrays.asList(accessRequestId), params, options);
    }
  }

  /** The `accreditations` operations. */
  public static final class Accreditations {
    private final Core core;

    Accreditations(Core core) {
      this.core = core;
    }

    /** Apply for accreditation: POST /v1/accreditations, params in the body. */
    public Object apply() {
      return apply(null, null);
    }

    public Object apply(Map<String, ?> params) {
      return apply(params, null);
    }

    public Object apply(Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.apply", Arrays.asList(), params, options);
    }

    /** Get an accreditation: GET /v1/accreditations/{accreditation_id}, params in the query. */
    public Object get(String accreditationId) {
      return get(accreditationId, null, null);
    }

    public Object get(String accreditationId, Map<String, ?> params) {
      return get(accreditationId, params, null);
    }

    public Object get(String accreditationId, Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.get", Arrays.asList(accreditationId), params, options);
    }

    /** List accreditations: GET /v1/accreditations, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.list", Arrays.asList(), params, options);
    }

    /** Renew an accreditation: POST /v1/accreditations/{accreditation_id}/renew, params in the body. */
    public Object renew(String accreditationId) {
      return renew(accreditationId, null, null);
    }

    public Object renew(String accreditationId, Map<String, ?> params) {
      return renew(accreditationId, params, null);
    }

    public Object renew(String accreditationId, Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.renew", Arrays.asList(accreditationId), params, options);
    }

    /** Answer staff: POST /v1/accreditations/{accreditation_id}/messages, params in the body. */
    public Object reply(String accreditationId) {
      return reply(accreditationId, null, null);
    }

    public Object reply(String accreditationId, Map<String, ?> params) {
      return reply(accreditationId, params, null);
    }

    public Object reply(String accreditationId, Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.reply", Arrays.asList(accreditationId), params, options);
    }

    /** Read the fact-checker limits: GET /v1/accreditations/usage, params in the query. */
    public Object usage() {
      return usage(null, null);
    }

    public Object usage(Map<String, ?> params) {
      return usage(params, null);
    }

    public Object usage(Map<String, ?> params, RequestOptions options) {
      return core.request("accreditations.usage", Arrays.asList(), params, options);
    }
  }

  /** The `addons` operations. */
  public static final class Addons {
    private final Core core;

    Addons(Core core) {
      this.core = core;
    }

    /** List the add-ons: GET /v1/billing/addons, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("addons.list", Arrays.asList(), params, options);
    }
  }

  /** The `agent_payments` operations. */
  public static final class AgentPayments {
    private final Core core;

    AgentPayments(Core core) {
      this.core = core;
    }

    /** Pay with a shared payment token: POST /v1/agent_payments, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("agent_payments.create", Arrays.asList(), params, options);
    }

    /** Get an agent payment: GET /v1/agent_payments/{agent_payment_id}, params in the query. */
    public Object get(String agentPaymentId) {
      return get(agentPaymentId, null, null);
    }

    public Object get(String agentPaymentId, Map<String, ?> params) {
      return get(agentPaymentId, params, null);
    }

    public Object get(String agentPaymentId, Map<String, ?> params, RequestOptions options) {
      return core.request("agent_payments.get", Arrays.asList(agentPaymentId), params, options);
    }

    /** List agent payments: GET /v1/agent_payments, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("agent_payments.list", Arrays.asList(), params, options);
    }
  }

  /** The `agent_prompts` operations. */
  public static final class AgentPrompts {
    private final Core core;

    AgentPrompts(Core core) {
      this.core = core;
    }

    /** Read an agent prompt: GET /v1/agent_prompts/{name}, params in the query. */
    public Object get(String name) {
      return get(name, null, null);
    }

    public Object get(String name, Map<String, ?> params) {
      return get(name, params, null);
    }

    public Object get(String name, Map<String, ?> params, RequestOptions options) {
      return core.request("agent_prompts.get", Arrays.asList(name), params, options);
    }

    /** List the agent prompts: GET /v1/agent_prompts, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("agent_prompts.list", Arrays.asList(), params, options);
    }
  }

  /** The `alert_rules` operations. */
  public static final class AlertRules {
    private final Core core;

    AlertRules(Core core) {
      this.core = core;
    }

    /** Add an alert rule: POST /v1/alert_rules, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("alert_rules.create", Arrays.asList(), params, options);
    }

    /** Delete an alert rule: DELETE /v1/alert_rules/{alert_rule_id}, params in the query. */
    public Object delete(String alertRuleId) {
      return delete(alertRuleId, null, null);
    }

    public Object delete(String alertRuleId, Map<String, ?> params) {
      return delete(alertRuleId, params, null);
    }

    public Object delete(String alertRuleId, Map<String, ?> params, RequestOptions options) {
      return core.request("alert_rules.delete", Arrays.asList(alertRuleId), params, options);
    }

    /** List the alert rules: GET /v1/alert_rules, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("alert_rules.list", Arrays.asList(), params, options);
    }

    /** Preview an alert's email: GET /v1/alert_rules/{alert_rule_id}/preview, params in the query. */
    public Object preview(String alertRuleId) {
      return preview(alertRuleId, null, null);
    }

    public Object preview(String alertRuleId, Map<String, ?> params) {
      return preview(alertRuleId, params, null);
    }

    public Object preview(String alertRuleId, Map<String, ?> params, RequestOptions options) {
      return core.request("alert_rules.preview", Arrays.asList(alertRuleId), params, options);
    }

    /** Change an alert rule: PATCH /v1/alert_rules/{alert_rule_id}, params in the body. */
    public Object update(String alertRuleId) {
      return update(alertRuleId, null, null);
    }

    public Object update(String alertRuleId, Map<String, ?> params) {
      return update(alertRuleId, params, null);
    }

    public Object update(String alertRuleId, Map<String, ?> params, RequestOptions options) {
      return core.request("alert_rules.update", Arrays.asList(alertRuleId), params, options);
    }
  }

  /** The `api_logs` operations. */
  public static final class ApiLogs {
    private final Core core;

    ApiLogs(Core core) {
      this.core = core;
    }

    /** Read an API request: GET /v1/request_logs/{request_id}, params in the query. */
    public Object get(String requestId) {
      return get(requestId, null, null);
    }

    public Object get(String requestId, Map<String, ?> params) {
      return get(requestId, params, null);
    }

    public Object get(String requestId, Map<String, ?> params, RequestOptions options) {
      return core.request("api_logs.get", Arrays.asList(requestId), params, options);
    }

    /** List API requests: GET /v1/request_logs, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("api_logs.list", Arrays.asList(), params, options);
    }
  }

  /** The `assistant_actions` operations. */
  public static final class AssistantActions {
    private final Core core;

    AssistantActions(Core core) {
      this.core = core;
    }

    /** Confirm a proposed action: POST /v1/assistant/actions/{action_id}/confirm, params in the body. */
    public Object confirm(String actionId) {
      return confirm(actionId, null, null);
    }

    public Object confirm(String actionId, Map<String, ?> params) {
      return confirm(actionId, params, null);
    }

    public Object confirm(String actionId, Map<String, ?> params, RequestOptions options) {
      return core.request("assistant_actions.confirm", Arrays.asList(actionId), params, options);
    }

    /** Reject a proposed action: POST /v1/assistant/actions/{action_id}/reject, params in the body. */
    public Object reject(String actionId) {
      return reject(actionId, null, null);
    }

    public Object reject(String actionId, Map<String, ?> params) {
      return reject(actionId, params, null);
    }

    public Object reject(String actionId, Map<String, ?> params, RequestOptions options) {
      return core.request("assistant_actions.reject", Arrays.asList(actionId), params, options);
    }
  }

  /** The `attestation_measurements` operations. */
  public static final class AttestationMeasurements {
    private final Core core;

    AttestationMeasurements(Core core) {
      this.core = core;
    }

    /** Register platform software for Level 2: POST /v1/systems/{system_id}/attestation_measurements, params in the body. */
    public Object create(String systemId) {
      return create(systemId, null, null);
    }

    public Object create(String systemId, Map<String, ?> params) {
      return create(systemId, params, null);
    }

    public Object create(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("attestation_measurements.create", Arrays.asList(systemId), params, options);
    }

    /** Remove platform software for Level 2: DELETE /v1/systems/{system_id}/attestation_measurements/{measurement_id}, params in the query. */
    public Object delete(String systemId, String measurementId) {
      return delete(systemId, measurementId, null, null);
    }

    public Object delete(String systemId, String measurementId, Map<String, ?> params) {
      return delete(systemId, measurementId, params, null);
    }

    public Object delete(String systemId, String measurementId, Map<String, ?> params, RequestOptions options) {
      return core.request("attestation_measurements.delete", Arrays.asList(systemId, measurementId), params, options);
    }

    /** List platform software for Level 2: GET /v1/systems/{system_id}/attestation_measurements, params in the query. */
    public Object list(String systemId) {
      return list(systemId, null, null);
    }

    public Object list(String systemId, Map<String, ?> params) {
      return list(systemId, params, null);
    }

    public Object list(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("attestation_measurements.list", Arrays.asList(systemId), params, options);
    }
  }

  /** The `attestations` operations. */
  public static final class Attestations {
    private final Core core;

    Attestations(Core core) {
      this.core = core;
    }

    /** Send Level 2 proof ahead: POST /v1/certificates/attestations, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("attestations.create", Arrays.asList(), params, options);
    }
  }

  /** The `badge` operations. */
  public static final class Badge {
    private final Core core;

    Badge(Core core) {
      this.core = core;
    }

    /** Read the badge: GET /v1/badge, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("badge.get", Arrays.asList(), params, options);
    }

    /** Read a badge's live state: GET /v1/public/badges/{badge_id}, params in the query. */
    public Object status(String badgeId) {
      return status(badgeId, null, null);
    }

    public Object status(String badgeId, Map<String, ?> params) {
      return status(badgeId, params, null);
    }

    public Object status(String badgeId, Map<String, ?> params, RequestOptions options) {
      return core.request("badge.status", Arrays.asList(badgeId), params, options);
    }

    /** Change the badge: PATCH /v1/badge, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("badge.update", Arrays.asList(), params, options);
    }
  }

  /** The `billing` operations. */
  public static final class Billing {
    private final Core core;

    Billing(Core core) {
      this.core = core;
    }

    /** Read billing and plan: GET /v1/billing, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("billing.get", Arrays.asList(), params, options);
    }
  }

  /** The `billing_activity` operations. */
  public static final class BillingActivity {
    private final Core core;

    BillingActivity(Core core) {
      this.core = core;
    }

    /** List changes to billing: GET /v1/billing/activity, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("billing_activity.list", Arrays.asList(), params, options);
    }
  }

  /** The `certificate_log` operations. */
  public static final class CertificateLog {
    private final Core core;

    CertificateLog(Core core) {
      this.core = core;
    }

    /** Prove the log only grew: GET /v1/public/certificate_log/proofs/consistency, params in the query. */
    public Object consistencyProof() {
      return consistencyProof(null, null);
    }

    public Object consistencyProof(Map<String, ?> params) {
      return consistencyProof(params, null);
    }

    public Object consistencyProof(Map<String, ?> params, RequestOptions options) {
      return core.request("certificate_log.consistency_proof", Arrays.asList(), params, options);
    }

    /** Get a log entry: GET /v1/public/certificate_log/entries/{index}, params in the query. */
    public Object get(String index) {
      return get(index, null, null);
    }

    public Object get(String index, Map<String, ?> params) {
      return get(index, params, null);
    }

    public Object get(String index, Map<String, ?> params, RequestOptions options) {
      return core.request("certificate_log.get", Arrays.asList(index), params, options);
    }

    /** Read the signed tree head: GET /v1/public/certificate_log/head, params in the query. */
    public Object head() {
      return head(null, null);
    }

    public Object head(Map<String, ?> params) {
      return head(params, null);
    }

    public Object head(Map<String, ?> params, RequestOptions options) {
      return core.request("certificate_log.head", Arrays.asList(), params, options);
    }

    /** Prove an entry is in the log: GET /v1/public/certificate_log/proofs/inclusion, params in the query. */
    public Object inclusionProof() {
      return inclusionProof(null, null);
    }

    public Object inclusionProof(Map<String, ?> params) {
      return inclusionProof(params, null);
    }

    public Object inclusionProof(Map<String, ?> params, RequestOptions options) {
      return core.request("certificate_log.inclusion_proof", Arrays.asList(), params, options);
    }

    /** Search the certificate log: GET /v1/public/certificate_log/entries, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("certificate_log.list", Arrays.asList(), params, options);
    }
  }

  /** The `certificates` operations. */
  public static final class Certificates {
    private final Core core;

    Certificates(Core core) {
      this.core = core;
    }

    /** Get an attestation nonce: POST /v1/certificates/attestation_nonce, params in the body. */
    public Object attestationNonce() {
      return attestationNonce(null, null);
    }

    public Object attestationNonce(Map<String, ?> params) {
      return attestationNonce(params, null);
    }

    public Object attestationNonce(Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.attestation_nonce", Arrays.asList(), params, options);
    }

    /** Request a certificate: POST /v1/certificates, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.create", Arrays.asList(), params, options);
    }

    /** Download a certificate: GET /v1/certificates/{certificate_id}/chain, params in the query. */
    public Object download(String certificateId) {
      return download(certificateId, null, null);
    }

    public Object download(String certificateId, Map<String, ?> params) {
      return download(certificateId, params, null);
    }

    public Object download(String certificateId, Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.download", Arrays.asList(certificateId), params, options);
    }

    /** Get a certificate: GET /v1/certificates/{certificate_id}, params in the query. */
    public Object get(String certificateId) {
      return get(certificateId, null, null);
    }

    public Object get(String certificateId, Map<String, ?> params) {
      return get(certificateId, params, null);
    }

    public Object get(String certificateId, Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.get", Arrays.asList(certificateId), params, options);
    }

    /** List certificates: GET /v1/certificates, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.list", Arrays.asList(), params, options);
    }

    /** Renew a certificate: POST /v1/certificates/{certificate_id}/renew, params in the body. */
    public Object renew(String certificateId) {
      return renew(certificateId, null, null);
    }

    public Object renew(String certificateId, Map<String, ?> params) {
      return renew(certificateId, params, null);
    }

    public Object renew(String certificateId, Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.renew", Arrays.asList(certificateId), params, options);
    }

    /** Revoke a certificate: POST /v1/certificates/{certificate_id}/revoke, params in the body. */
    public Object revoke(String certificateId) {
      return revoke(certificateId, null, null);
    }

    public Object revoke(String certificateId, Map<String, ?> params) {
      return revoke(certificateId, params, null);
    }

    public Object revoke(String certificateId, Map<String, ?> params, RequestOptions options) {
      return core.request("certificates.revoke", Arrays.asList(certificateId), params, options);
    }
  }

  /** The `checkout_sessions` operations. */
  public static final class CheckoutSessions {
    private final Core core;

    CheckoutSessions(Core core) {
      this.core = core;
    }

    /** Start a checkout: POST /v1/checkout_sessions, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("checkout_sessions.create", Arrays.asList(), params, options);
    }
  }

  /** The `classifications` operations. */
  public static final class Classifications {
    private final Core core;

    Classifications(Core core) {
      this.core = core;
    }

    /** Classify a text: POST /v1/classifications, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("classifications.create", Arrays.asList(), params, options);
    }
  }

  /** The `compliance` operations. */
  public static final class Compliance {
    private final Core core;

    Compliance(Core core) {
      this.core = core;
    }

    /** Export the checks: GET /v1/compliance/export, params in the query. */
    public Object export() {
      return export(null, null);
    }

    public Object export(Map<String, ?> params) {
      return export(params, null);
    }

    public Object export(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance.export", Arrays.asList(), params, options);
    }

    /** Read the compliance center: GET /v1/compliance, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance.get", Arrays.asList(), params, options);
    }
  }

  /** The `compliance_alerts` operations. */
  public static final class ComplianceAlerts {
    private final Core core;

    ComplianceAlerts(Core core) {
      this.core = core;
    }

    /** Acknowledge an alert: POST /v1/compliance/alerts/{compliance_alert_id}/acknowledge, params in the body. */
    public Object acknowledge(String complianceAlertId) {
      return acknowledge(complianceAlertId, null, null);
    }

    public Object acknowledge(String complianceAlertId, Map<String, ?> params) {
      return acknowledge(complianceAlertId, params, null);
    }

    public Object acknowledge(String complianceAlertId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_alerts.acknowledge", Arrays.asList(complianceAlertId), params, options);
    }

    /** List compliance alerts: GET /v1/compliance/alerts, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_alerts.list", Arrays.asList(), params, options);
    }
  }

  /** The `compliance_checks` operations. */
  public static final class ComplianceChecks {
    private final Core core;

    ComplianceChecks(Core core) {
      this.core = core;
    }

    /** Get a compliance check: GET /v1/compliance/checks/{compliance_check_id}, params in the query. */
    public Object get(String complianceCheckId) {
      return get(complianceCheckId, null, null);
    }

    public Object get(String complianceCheckId, Map<String, ?> params) {
      return get(complianceCheckId, params, null);
    }

    public Object get(String complianceCheckId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_checks.get", Arrays.asList(complianceCheckId), params, options);
    }

    /** List compliance checks: GET /v1/compliance/checks, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_checks.list", Arrays.asList(), params, options);
    }

    /** Run a compliance check: POST /v1/compliance/checks/{compliance_check_id}/run, params in the body. */
    public Object run(String complianceCheckId) {
      return run(complianceCheckId, null, null);
    }

    public Object run(String complianceCheckId, Map<String, ?> params) {
      return run(complianceCheckId, params, null);
    }

    public Object run(String complianceCheckId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_checks.run", Arrays.asList(complianceCheckId), params, options);
    }

    /** Change a compliance check: PATCH /v1/compliance/checks/{compliance_check_id}, params in the body. */
    public Object update(String complianceCheckId) {
      return update(complianceCheckId, null, null);
    }

    public Object update(String complianceCheckId, Map<String, ?> params) {
      return update(complianceCheckId, params, null);
    }

    public Object update(String complianceCheckId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_checks.update", Arrays.asList(complianceCheckId), params, options);
    }
  }

  /** The `compliance_packs` operations. */
  public static final class CompliancePacks {
    private final Core core;

    CompliancePacks(Core core) {
      this.core = core;
    }

    /** List compliance packs: GET /v1/compliance/packs, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_packs.list", Arrays.asList(), params, options);
    }

    /** Add or cancel the compliance pack: PATCH /v1/compliance/packs/{system_id}, params in the body. */
    public Object update(String systemId) {
      return update(systemId, null, null);
    }

    public Object update(String systemId, Map<String, ?> params) {
      return update(systemId, params, null);
    }

    public Object update(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_packs.update", Arrays.asList(systemId), params, options);
    }
  }

  /** The `compliance_tasks` operations. */
  public static final class ComplianceTasks {
    private final Core core;

    ComplianceTasks(Core core) {
      this.core = core;
    }

    /** Close a compliance task: POST /v1/compliance/tasks/{compliance_task_id}/close, params in the body. */
    public Object close(String complianceTaskId) {
      return close(complianceTaskId, null, null);
    }

    public Object close(String complianceTaskId, Map<String, ?> params) {
      return close(complianceTaskId, params, null);
    }

    public Object close(String complianceTaskId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_tasks.close", Arrays.asList(complianceTaskId), params, options);
    }

    /** List compliance tasks: GET /v1/compliance/tasks, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_tasks.list", Arrays.asList(), params, options);
    }

    /** Change a compliance task: PATCH /v1/compliance/tasks/{compliance_task_id}, params in the body. */
    public Object update(String complianceTaskId) {
      return update(complianceTaskId, null, null);
    }

    public Object update(String complianceTaskId, Map<String, ?> params) {
      return update(complianceTaskId, params, null);
    }

    public Object update(String complianceTaskId, Map<String, ?> params, RequestOptions options) {
      return core.request("compliance_tasks.update", Arrays.asList(complianceTaskId), params, options);
    }
  }

  /** The `connections` operations. */
  public static final class Connections {
    private final Core core;

    Connections(Core core) {
      this.core = core;
    }

    /** Disconnect Slack or Teams: DELETE /v1/connections/{connection_id}, params in the query. */
    public Object disconnect(String connectionId) {
      return disconnect(connectionId, null, null);
    }

    public Object disconnect(String connectionId, Map<String, ?> params) {
      return disconnect(connectionId, params, null);
    }

    public Object disconnect(String connectionId, Map<String, ?> params, RequestOptions options) {
      return core.request("connections.disconnect", Arrays.asList(connectionId), params, options);
    }

    /** List the alert connections: GET /v1/connections, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("connections.list", Arrays.asList(), params, options);
    }
  }

  /** The `conversations` operations. */
  public static final class Conversations {
    private final Core core;

    Conversations(Core core) {
      this.core = core;
    }

    /** Ask the assistant: POST /v1/assistant/messages, params in the body. */
    public Object ask() {
      return ask(null, null);
    }

    public Object ask(Map<String, ?> params) {
      return ask(params, null);
    }

    public Object ask(Map<String, ?> params, RequestOptions options) {
      return core.request("conversations.ask", Arrays.asList(), params, options);
    }

    /** Delete a conversation: DELETE /v1/assistant/conversations/{conversation_id}, params in the query. */
    public Object delete(String conversationId) {
      return delete(conversationId, null, null);
    }

    public Object delete(String conversationId, Map<String, ?> params) {
      return delete(conversationId, params, null);
    }

    public Object delete(String conversationId, Map<String, ?> params, RequestOptions options) {
      return core.request("conversations.delete", Arrays.asList(conversationId), params, options);
    }

    /** Read a conversation: GET /v1/assistant/conversations/{conversation_id}, params in the query. */
    public Object get(String conversationId) {
      return get(conversationId, null, null);
    }

    public Object get(String conversationId, Map<String, ?> params) {
      return get(conversationId, params, null);
    }

    public Object get(String conversationId, Map<String, ?> params, RequestOptions options) {
      return core.request("conversations.get", Arrays.asList(conversationId), params, options);
    }

    /** List your conversations: GET /v1/assistant/conversations, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("conversations.list", Arrays.asList(), params, options);
    }

    /** Keep a conversation: PUT /v1/assistant/conversations/{conversation_id}, params in the body. */
    public Object save(String conversationId) {
      return save(conversationId, null, null);
    }

    public Object save(String conversationId, Map<String, ?> params) {
      return save(conversationId, params, null);
    }

    public Object save(String conversationId, Map<String, ?> params, RequestOptions options) {
      return core.request("conversations.save", Arrays.asList(conversationId), params, options);
    }
  }

  /** The `credit` operations. */
  public static final class Credit {
    private final Core core;

    Credit(Core core) {
      this.core = core;
    }

    /** Buy credit: POST /v1/credit, params in the body. */
    public Object buy() {
      return buy(null, null);
    }

    public Object buy(Map<String, ?> params) {
      return buy(params, null);
    }

    public Object buy(Map<String, ?> params, RequestOptions options) {
      return core.request("credit.buy", Arrays.asList(), params, options);
    }
  }

  /** The `detection_membership` operations. */
  public static final class DetectionMembership {
    private final Core core;

    DetectionMembership(Core core) {
      this.core = core;
    }

    /** Read the detection membership: GET /v1/detection_membership, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("detection_membership.get", Arrays.asList(), params, options);
    }

    /** Join shared detection: POST /v1/detection_membership/join, params in the body. */
    public Object join() {
      return join(null, null);
    }

    public Object join(Map<String, ?> params) {
      return join(params, null);
    }

    public Object join(Map<String, ?> params, RequestOptions options) {
      return core.request("detection_membership.join", Arrays.asList(), params, options);
    }

    /** Leave shared detection: POST /v1/detection_membership/leave, params in the body. */
    public Object leave() {
      return leave(null, null);
    }

    public Object leave(Map<String, ?> params) {
      return leave(params, null);
    }

    public Object leave(Map<String, ?> params, RequestOptions options) {
      return core.request("detection_membership.leave", Arrays.asList(), params, options);
    }

    /** Change the detection membership: PATCH /v1/detection_membership, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("detection_membership.update", Arrays.asList(), params, options);
    }
  }

  /** The `detection_settings` operations. */
  public static final class DetectionSettings {
    private final Core core;

    DetectionSettings(Core core) {
      this.core = core;
    }

    /** Read the detection settings: GET /v1/settings/detection, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("detection_settings.get", Arrays.asList(), params, options);
    }
  }

  /** The `disclosure_kits` operations. */
  public static final class DisclosureKits {
    private final Core core;

    DisclosureKits(Core core) {
      this.core = core;
    }

    /** Download the label assets: GET /v1/systems/{system_id}/disclosure_kit/assets, params in the query. */
    public Object assets(String systemId) {
      return assets(systemId, null, null);
    }

    public Object assets(String systemId, Map<String, ?> params) {
      return assets(systemId, params, null);
    }

    public Object assets(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("disclosure_kits.assets", Arrays.asList(systemId), params, options);
    }

    /** Read a disclosure kit: GET /v1/systems/{system}/disclosure_kit, params in the query. */
    public Object get(String system) {
      return get(system, null, null);
    }

    public Object get(String system, Map<String, ?> params) {
      return get(system, params, null);
    }

    public Object get(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("disclosure_kits.get", Arrays.asList(system), params, options);
    }

    /** Change a disclosure kit: PATCH /v1/systems/{system}/disclosure_kit, params in the body. */
    public Object update(String system) {
      return update(system, null, null);
    }

    public Object update(String system, Map<String, ?> params) {
      return update(system, params, null);
    }

    public Object update(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("disclosure_kits.update", Arrays.asList(system), params, options);
    }
  }

  /** The `disclosure_labels` operations. */
  public static final class DisclosureLabels {
    private final Core core;

    DisclosureLabels(Core core) {
      this.core = core;
    }

    /** List the disclosure labels: GET /v1/public/disclosure/labels, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("disclosure_labels.list", Arrays.asList(), params, options);
    }
  }

  /** The `domains` operations. */
  public static final class Domains {
    private final Core core;

    Domains(Core core) {
      this.core = core;
    }

    /** Add a domain: POST /v1/domains, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("domains.create", Arrays.asList(), params, options);
    }

    /** Remove a domain: DELETE /v1/domains/{domain_id}, params in the query. */
    public Object delete(String domainId) {
      return delete(domainId, null, null);
    }

    public Object delete(String domainId, Map<String, ?> params) {
      return delete(domainId, params, null);
    }

    public Object delete(String domainId, Map<String, ?> params, RequestOptions options) {
      return core.request("domains.delete", Arrays.asList(domainId), params, options);
    }

    /** Get a domain: GET /v1/domains/{domain_id}, params in the query. */
    public Object get(String domainId) {
      return get(domainId, null, null);
    }

    public Object get(String domainId, Map<String, ?> params) {
      return get(domainId, params, null);
    }

    public Object get(String domainId, Map<String, ?> params, RequestOptions options) {
      return core.request("domains.get", Arrays.asList(domainId), params, options);
    }

    /** List domains: GET /v1/domains, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("domains.list", Arrays.asList(), params, options);
    }

    /** Validate a domain now: POST /v1/domains/{domain_id}/validate, params in the body. */
    public Object validate(String domainId) {
      return validate(domainId, null, null);
    }

    public Object validate(String domainId, Map<String, ?> params) {
      return validate(domainId, params, null);
    }

    public Object validate(String domainId, Map<String, ?> params, RequestOptions options) {
      return core.request("domains.validate", Arrays.asList(domainId), params, options);
    }
  }

  /** The `downloads` operations. */
  public static final class Downloads {
    private final Core core;

    Downloads(Core core) {
      this.core = core;
    }

    /** List downloads: GET /v1/downloads, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("downloads.list", Arrays.asList(), params, options);
    }
  }

  /** The `enrolment_tokens` operations. */
  public static final class EnrolmentTokens {
    private final Core core;

    EnrolmentTokens(Core core) {
      this.core = core;
    }

    /** Create an enrolment token: POST /v1/systems/{system}/enrolment_tokens, params in the body. */
    public Object create(String system) {
      return create(system, null, null);
    }

    public Object create(String system, Map<String, ?> params) {
      return create(system, params, null);
    }

    public Object create(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("enrolment_tokens.create", Arrays.asList(system), params, options);
    }

    /** List ACME and EST credentials: GET /v1/enrolment_tokens, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("enrolment_tokens.list", Arrays.asList(), params, options);
    }

    /** Revoke an ACME or EST credential: POST /v1/enrolment_tokens/{enrolment_token_id}/revoke, params in the body. */
    public Object revoke(String enrolmentTokenId) {
      return revoke(enrolmentTokenId, null, null);
    }

    public Object revoke(String enrolmentTokenId, Map<String, ?> params) {
      return revoke(enrolmentTokenId, params, null);
    }

    public Object revoke(String enrolmentTokenId, Map<String, ?> params, RequestOptions options) {
      return core.request("enrolment_tokens.revoke", Arrays.asList(enrolmentTokenId), params, options);
    }
  }

  /** The `event_types` operations. */
  public static final class EventTypes {
    private final Core core;

    EventTypes(Core core) {
      this.core = core;
    }

    /** List event types: GET /v1/event_types, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("event_types.list", Arrays.asList(), params, options);
    }
  }

  /** The `events` operations. */
  public static final class Events {
    private final Core core;

    Events(Core core) {
      this.core = core;
    }

    /** Read an event: GET /v1/events/{event_id}, params in the query. */
    public Object get(String eventId) {
      return get(eventId, null, null);
    }

    public Object get(String eventId, Map<String, ?> params) {
      return get(eventId, params, null);
    }

    public Object get(String eventId, Map<String, ?> params, RequestOptions options) {
      return core.request("events.get", Arrays.asList(eventId), params, options);
    }

    /** List events: GET /v1/events, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("events.list", Arrays.asList(), params, options);
    }

    /** Follow the live events: GET /v1/realtime, params in the query. */
    public Object stream() {
      return stream(null, null);
    }

    public Object stream(Map<String, ?> params) {
      return stream(params, null);
    }

    public Object stream(Map<String, ?> params, RequestOptions options) {
      return core.request("events.stream", Arrays.asList(), params, options);
    }
  }

  /** The `evidence_packs` operations. */
  public static final class EvidencePacks {
    private final Core core;

    EvidencePacks(Core core) {
      this.core = core;
    }

    /** Compare two evidence packs: GET /v1/evidence_packs/{evidence_pack_id}/compare, params in the query. */
    public Object compare(String evidencePackId) {
      return compare(evidencePackId, null, null);
    }

    public Object compare(String evidencePackId, Map<String, ?> params) {
      return compare(evidencePackId, params, null);
    }

    public Object compare(String evidencePackId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.compare", Arrays.asList(evidencePackId), params, options);
    }

    /** Compare two versions: GET /v1/systems/{system_id}/evidence_packs/compare, params in the query. */
    public Object compareVersions(String systemId) {
      return compareVersions(systemId, null, null);
    }

    public Object compareVersions(String systemId, Map<String, ?> params) {
      return compareVersions(systemId, params, null);
    }

    public Object compareVersions(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.compare_versions", Arrays.asList(systemId), params, options);
    }

    /** Download an evidence pack: GET /v1/evidence_packs/{evidence_pack_id}/download, params in the query. */
    public Object download(String evidencePackId) {
      return download(evidencePackId, null, null);
    }

    public Object download(String evidencePackId, Map<String, ?> params) {
      return download(evidencePackId, params, null);
    }

    public Object download(String evidencePackId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.download", Arrays.asList(evidencePackId), params, options);
    }

    /** Generate an evidence pack: POST /v1/systems/{system}/evidence_packs/generate, params in the body. */
    public Object generate(String system) {
      return generate(system, null, null);
    }

    public Object generate(String system, Map<String, ?> params) {
      return generate(system, params, null);
    }

    public Object generate(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.generate", Arrays.asList(system), params, options);
    }

    /** Get an evidence pack: GET /v1/evidence_packs/{evidence_pack_id}, params in the query. */
    public Object get(String evidencePackId) {
      return get(evidencePackId, null, null);
    }

    public Object get(String evidencePackId, Map<String, ?> params) {
      return get(evidencePackId, params, null);
    }

    public Object get(String evidencePackId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.get", Arrays.asList(evidencePackId), params, options);
    }

    /** List evidence packs: GET /v1/evidence_packs, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.list", Arrays.asList(), params, options);
    }

    /** List a system's evidence pack versions: GET /v1/systems/{system}/evidence_packs, params in the query. */
    public Object listVersions(String system) {
      return listVersions(system, null, null);
    }

    public Object listVersions(String system, Map<String, ?> params) {
      return listVersions(system, params, null);
    }

    public Object listVersions(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.list_versions", Arrays.asList(system), params, options);
    }

    /** Share an evidence pack: POST /v1/evidence_packs/{evidence_pack_id}/share, params in the body. */
    public Object share(String evidencePackId) {
      return share(evidencePackId, null, null);
    }

    public Object share(String evidencePackId, Map<String, ?> params) {
      return share(evidencePackId, params, null);
    }

    public Object share(String evidencePackId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_packs.share", Arrays.asList(evidencePackId), params, options);
    }
  }

  /** The `evidence_record` operations. */
  public static final class EvidenceRecord {
    private final Core core;

    EvidenceRecord(Core core) {
      this.core = core;
    }

    /** Download the basic evidence record: GET /v1/systems/{system}/evidence_record/download, params in the query. */
    public Object download(String system) {
      return download(system, null, null);
    }

    public Object download(String system, Map<String, ?> params) {
      return download(system, params, null);
    }

    public Object download(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_record.download", Arrays.asList(system), params, options);
    }

    /** Read the basic evidence record: GET /v1/systems/{system}/evidence_record, params in the query. */
    public Object get(String system) {
      return get(system, null, null);
    }

    public Object get(String system, Map<String, ?> params) {
      return get(system, params, null);
    }

    public Object get(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_record.get", Arrays.asList(system), params, options);
    }

    /** Share the basic evidence record: POST /v1/systems/{system}/evidence_record/share, params in the body. */
    public Object share(String system) {
      return share(system, null, null);
    }

    public Object share(String system, Map<String, ?> params) {
      return share(system, params, null);
    }

    public Object share(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_record.share", Arrays.asList(system), params, options);
    }
  }

  /** The `evidence_shares` operations. */
  public static final class EvidenceShares {
    private final Core core;

    EvidenceShares(Core core) {
      this.core = core;
    }

    /** List shares: GET /v1/evidence_packs/{evidence_pack_id}/shares, params in the query. */
    public Object list(String evidencePackId) {
      return list(evidencePackId, null, null);
    }

    public Object list(String evidencePackId, Map<String, ?> params) {
      return list(evidencePackId, params, null);
    }

    public Object list(String evidencePackId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_shares.list", Arrays.asList(evidencePackId), params, options);
    }

    /** Download a shared evidence export: GET /v1/public/shares/{token}, params in the query. */
    public Object open(String token) {
      return open(token, null, null);
    }

    public Object open(String token, Map<String, ?> params) {
      return open(token, params, null);
    }

    public Object open(String token, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_shares.open", Arrays.asList(token), params, options);
    }

    /** Revoke a share: POST /v1/evidence_packs/{evidence_pack_id}/shares/{share_id}/revoke, params in the body. */
    public Object revoke(String evidencePackId, String shareId) {
      return revoke(evidencePackId, shareId, null, null);
    }

    public Object revoke(String evidencePackId, String shareId, Map<String, ?> params) {
      return revoke(evidencePackId, shareId, params, null);
    }

    public Object revoke(String evidencePackId, String shareId, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_shares.revoke", Arrays.asList(evidencePackId, shareId), params, options);
    }

    /** Read a shared evidence export: GET /v1/public/shares/{token}/view, params in the query. */
    public Object view(String token) {
      return view(token, null, null);
    }

    public Object view(String token, Map<String, ?> params) {
      return view(token, params, null);
    }

    public Object view(String token, Map<String, ?> params, RequestOptions options) {
      return core.request("evidence_shares.view", Arrays.asList(token), params, options);
    }
  }

  /** The `external_schemes` operations. */
  public static final class ExternalSchemes {
    private final Core core;

    ExternalSchemes(Core core) {
      this.core = core;
    }

    /** List the external schemes: GET /v1/external_schemes, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("external_schemes.list", Arrays.asList(), params, options);
    }

    /** List the schemes widar reads: GET /v1/public/external_schemes, params in the query. */
    public Object listPublic() {
      return listPublic(null, null);
    }

    public Object listPublic(Map<String, ?> params) {
      return listPublic(params, null);
    }

    public Object listPublic(Map<String, ?> params, RequestOptions options) {
      return core.request("external_schemes.list_public", Arrays.asList(), params, options);
    }
  }

  /** The `held_items` operations. */
  public static final class HeldItems {
    private final Core core;

    HeldItems(Core core) {
      this.core = core;
    }

    /** List held work: GET /v1/billing/held_items, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("held_items.list", Arrays.asList(), params, options);
    }
  }

  /** The `hosted_manifests` operations. */
  public static final class HostedManifests {
    private final Core core;

    HostedManifests(Core core) {
      this.core = core;
    }

    /** Fetch a hosted manifest: GET /v1/public/manifests/{public_id}, params in the query. */
    public Object get(String publicId) {
      return get(publicId, null, null);
    }

    public Object get(String publicId, Map<String, ?> params) {
      return get(publicId, params, null);
    }

    public Object get(String publicId, Map<String, ?> params, RequestOptions options) {
      return core.request("hosted_manifests.get", Arrays.asList(publicId), params, options);
    }
  }

  /** The `install_manifests` operations. */
  public static final class InstallManifests {
    private final Core core;

    InstallManifests(Core core) {
      this.core = core;
    }

    /** Send a sidecar or self-hosted install's finished manifest for recovery: POST /v1/installs/{install_id}/manifests, params in the body. */
    public Object create(String installId) {
      return create(installId, null, null);
    }

    public Object create(String installId, Map<String, ?> params) {
      return create(installId, params, null);
    }

    public Object create(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("install_manifests.create", Arrays.asList(installId), params, options);
    }
  }

  /** The `install_signatures` operations. */
  public static final class InstallSignatures {
    private final Core core;

    InstallSignatures(Core core) {
      this.core = core;
    }

    /** Sign a claim's digest for a sidecar or self-hosted install with its system's certificate: POST /v1/installs/{install_id}/signatures, params in the body. */
    public Object create(String installId) {
      return create(installId, null, null);
    }

    public Object create(String installId, Map<String, ?> params) {
      return create(installId, params, null);
    }

    public Object create(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("install_signatures.create", Arrays.asList(installId), params, options);
    }
  }

  /** The `installs` operations. */
  public static final class Installs {
    private final Core core;

    Installs(Core core) {
      this.core = core;
    }

    /** Enrol a sidecar or a self-hosted install with an enrolment token: POST /v1/installs/enrol, params in the body. */
    public Object enrol() {
      return enrol(null, null);
    }

    public Object enrol(Map<String, ?> params) {
      return enrol(params, null);
    }

    public Object enrol(Map<String, ?> params, RequestOptions options) {
      return core.request("installs.enrol", Arrays.asList(), params, options);
    }

    /** Get an install: GET /v1/installs/{install_id}, params in the query. */
    public Object get(String installId) {
      return get(installId, null, null);
    }

    public Object get(String installId, Map<String, ?> params) {
      return get(installId, params, null);
    }

    public Object get(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("installs.get", Arrays.asList(installId), params, options);
    }

    /** Fetch an install's watermark keys: GET /v1/installs/{install_id}/keys, params in the query. */
    public Object keys(String installId) {
      return keys(installId, null, null);
    }

    public Object keys(String installId, Map<String, ?> params) {
      return keys(installId, params, null);
    }

    public Object keys(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("installs.keys", Arrays.asList(installId), params, options);
    }

    /** List installs: GET /v1/installs, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("installs.list", Arrays.asList(), params, options);
    }

    /** Send an install's output records: POST /v1/installs/{install_id}/records, params in the body. */
    public Object records(String installId) {
      return records(installId, null, null);
    }

    public Object records(String installId, Map<String, ?> params) {
      return records(installId, params, null);
    }

    public Object records(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("installs.records", Arrays.asList(installId), params, options);
    }

    /** Register a running install: POST /v1/installs, params in the body. */
    public Object register() {
      return register(null, null);
    }

    public Object register(Map<String, ?> params) {
      return register(params, null);
    }

    public Object register(Map<String, ?> params, RequestOptions options) {
      return core.request("installs.register", Arrays.asList(), params, options);
    }

    /** Report an install's usage: POST /v1/installs/{install_id}/reports, params in the body. */
    public Object report(String installId) {
      return report(installId, null, null);
    }

    public Object report(String installId, Map<String, ?> params) {
      return report(installId, params, null);
    }

    public Object report(String installId, Map<String, ?> params, RequestOptions options) {
      return core.request("installs.report", Arrays.asList(installId), params, options);
    }
  }

  /** The `interop_verifications` operations. */
  public static final class InteropVerifications {
    private final Core core;

    InteropVerifications(Core core) {
      this.core = core;
    }

    /** Check through the interoperable endpoint: POST /v1/public/interop/verifications, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("interop_verifications.create", Arrays.asList(), params, options);
    }
  }

  /** The `invites` operations. */
  public static final class Invites {
    private final Core core;

    Invites(Core core) {
      this.core = core;
    }

    /** List the pending invitations: GET /v1/invites, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("invites.list", Arrays.asList(), params, options);
    }
  }

  /** The `key_check` operations. */
  public static final class KeyCheck {
    private final Core core;

    KeyCheck(Core core) {
      this.core = core;
    }

    /** Check a key: GET /v1/key_check, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("key_check.get", Arrays.asList(), params, options);
    }
  }

  /** The `keys` operations. */
  public static final class Keys {
    private final Core core;

    Keys(Core core) {
      this.core = core;
    }

    /** Create an API key: POST /v1/keys, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("keys.create", Arrays.asList(), params, options);
    }

    /** List API keys: GET /v1/keys, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("keys.list", Arrays.asList(), params, options);
    }

    /** Revoke an API key: DELETE /v1/keys/{key_id}, params in the query. */
    public Object revoke(String keyId) {
      return revoke(keyId, null, null);
    }

    public Object revoke(String keyId, Map<String, ?> params) {
      return revoke(keyId, params, null);
    }

    public Object revoke(String keyId, Map<String, ?> params, RequestOptions options) {
      return core.request("keys.revoke", Arrays.asList(keyId), params, options);
    }

    /** Roll an API key: POST /v1/keys/{key_id}/roll, params in the body. */
    public Object roll(String keyId) {
      return roll(keyId, null, null);
    }

    public Object roll(String keyId, Map<String, ?> params) {
      return roll(keyId, params, null);
    }

    public Object roll(String keyId, Map<String, ?> params, RequestOptions options) {
      return core.request("keys.roll", Arrays.asList(keyId), params, options);
    }

    /** Change an API key: PATCH /v1/keys/{key_id}, params in the body. */
    public Object update(String keyId) {
      return update(keyId, null, null);
    }

    public Object update(String keyId, Map<String, ?> params) {
      return update(keyId, params, null);
    }

    public Object update(String keyId, Map<String, ?> params, RequestOptions options) {
      return core.request("keys.update", Arrays.asList(keyId), params, options);
    }
  }

  /** The `legal_entity` operations. */
  public static final class LegalEntity {
    private final Core core;

    LegalEntity(Core core) {
      this.core = core;
    }

    /** Read the legal entity: GET /v1/legal_entity, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("legal_entity.get", Arrays.asList(), params, options);
    }

    /** Submit the legal entity: POST /v1/legal_entity/submit, params in the body. */
    public Object submit() {
      return submit(null, null);
    }

    public Object submit(Map<String, ?> params) {
      return submit(params, null);
    }

    public Object submit(Map<String, ?> params, RequestOptions options) {
      return core.request("legal_entity.submit", Arrays.asList(), params, options);
    }

    /** Change the legal entity: PATCH /v1/legal_entity, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("legal_entity.update", Arrays.asList(), params, options);
    }

    /** Withdraw the legal entity: POST /v1/legal_entity/withdraw, params in the body. */
    public Object withdraw() {
      return withdraw(null, null);
    }

    public Object withdraw(Map<String, ?> params) {
      return withdraw(params, null);
    }

    public Object withdraw(Map<String, ?> params, RequestOptions options) {
      return core.request("legal_entity.withdraw", Arrays.asList(), params, options);
    }
  }

  /** The `legal_entity_messages` operations. */
  public static final class LegalEntityMessages {
    private final Core core;

    LegalEntityMessages(Core core) {
      this.core = core;
    }

    /** Reply to staff: POST /v1/legal_entity/messages, params in the body. */
    public Object reply() {
      return reply(null, null);
    }

    public Object reply(Map<String, ?> params) {
      return reply(params, null);
    }

    public Object reply(Map<String, ?> params, RequestOptions options) {
      return core.request("legal_entity_messages.reply", Arrays.asList(), params, options);
    }
  }

  /** The `licensees` operations. */
  public static final class Licensees {
    private final Core core;

    Licensees(Core core) {
      this.core = core;
    }

    /** Add a licensee record: POST /v1/systems/{system_id}/licensees, params in the body. */
    public Object create(String systemId) {
      return create(systemId, null, null);
    }

    public Object create(String systemId, Map<String, ?> params) {
      return create(systemId, params, null);
    }

    public Object create(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("licensees.create", Arrays.asList(systemId), params, options);
    }

    /** List licensee records: GET /v1/systems/{system_id}/licensees, params in the query. */
    public Object list(String systemId) {
      return list(systemId, null, null);
    }

    public Object list(String systemId, Map<String, ?> params) {
      return list(systemId, params, null);
    }

    public Object list(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("licensees.list", Arrays.asList(systemId), params, options);
    }
  }

  /** The `manifests` operations. */
  public static final class Manifests {
    private final Core core;

    Manifests(Core core) {
      this.core = core;
    }

    /** Send a manifest for recovery: POST /v1/manifests, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("manifests.create", Arrays.asList(), params, options);
    }

    /** Download a manifest: GET /v1/manifests/{manifest_id}/c2pa, params in the query. */
    public Object download(String manifestId) {
      return download(manifestId, null, null);
    }

    public Object download(String manifestId, Map<String, ?> params) {
      return download(manifestId, params, null);
    }

    public Object download(String manifestId, Map<String, ?> params, RequestOptions options) {
      return core.request("manifests.download", Arrays.asList(manifestId), params, options);
    }

    /** Get a manifest: GET /v1/manifests/{manifest_id}, params in the query. */
    public Object get(String manifestId) {
      return get(manifestId, null, null);
    }

    public Object get(String manifestId, Map<String, ?> params) {
      return get(manifestId, params, null);
    }

    public Object get(String manifestId, Map<String, ?> params, RequestOptions options) {
      return core.request("manifests.get", Arrays.asList(manifestId), params, options);
    }
  }

  /** The `mark_records` operations. */
  public static final class MarkRecords {
    private final Core core;

    MarkRecords(Core core) {
      this.core = core;
    }

    /** Get a mark record: GET /v1/mark_records/{mark_record_id}, params in the query. */
    public Object get(String markRecordId) {
      return get(markRecordId, null, null);
    }

    public Object get(String markRecordId, Map<String, ?> params) {
      return get(markRecordId, params, null);
    }

    public Object get(String markRecordId, Map<String, ?> params, RequestOptions options) {
      return core.request("mark_records.get", Arrays.asList(markRecordId), params, options);
    }

    /** List mark records: GET /v1/mark_records, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("mark_records.list", Arrays.asList(), params, options);
    }
  }

  /** The `marking` operations. */
  public static final class Marking {
    private final Core core;

    Marking(Core core) {
      this.core = core;
    }

    /** Export marking volume: GET /v1/marking/export, params in the query. */
    public Object export() {
      return export(null, null);
    }

    public Object export(Map<String, ?> params) {
      return export(params, null);
    }

    public Object export(Map<String, ?> params, RequestOptions options) {
      return core.request("marking.export", Arrays.asList(), params, options);
    }
  }

  /** The `marking_batches` operations. */
  public static final class MarkingBatches {
    private final Core core;

    MarkingBatches(Core core) {
      this.core = core;
    }

    /** Sign many PDFs: POST /v1/marking_batches, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("marking_batches.create", Arrays.asList(), params, options);
    }

    /** Download a marking batch: GET /v1/marking_batches/{marking_batch_id}/download, params in the query. */
    public Object download(String markingBatchId) {
      return download(markingBatchId, null, null);
    }

    public Object download(String markingBatchId, Map<String, ?> params) {
      return download(markingBatchId, params, null);
    }

    public Object download(String markingBatchId, Map<String, ?> params, RequestOptions options) {
      return core.request("marking_batches.download", Arrays.asList(markingBatchId), params, options);
    }

    /** Get a marking batch: GET /v1/marking_batches/{marking_batch_id}, params in the query. */
    public Object get(String markingBatchId) {
      return get(markingBatchId, null, null);
    }

    public Object get(String markingBatchId, Map<String, ?> params) {
      return get(markingBatchId, params, null);
    }

    public Object get(String markingBatchId, Map<String, ?> params, RequestOptions options) {
      return core.request("marking_batches.get", Arrays.asList(markingBatchId), params, options);
    }

    /** List batches: GET /v1/marking_batches, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("marking_batches.list", Arrays.asList(), params, options);
    }
  }

  /** The `marking_failures` operations. */
  public static final class MarkingFailures {
    private final Core core;

    MarkingFailures(Core core) {
      this.core = core;
    }

    /** Read a marking failure: GET /v1/marking_failures/{failure_id}, params in the query. */
    public Object get(String failureId) {
      return get(failureId, null, null);
    }

    public Object get(String failureId, Map<String, ?> params) {
      return get(failureId, params, null);
    }

    public Object get(String failureId, Map<String, ?> params, RequestOptions options) {
      return core.request("marking_failures.get", Arrays.asList(failureId), params, options);
    }

    /** List marking failures: GET /v1/marking_failures, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("marking_failures.list", Arrays.asList(), params, options);
    }

    /** Resolve a marking failure: POST /v1/marking_failures/{marking_failure_id}/resolve, params in the body. */
    public Object resolve(String markingFailureId) {
      return resolve(markingFailureId, null, null);
    }

    public Object resolve(String markingFailureId, Map<String, ?> params) {
      return resolve(markingFailureId, params, null);
    }

    public Object resolve(String markingFailureId, Map<String, ?> params, RequestOptions options) {
      return core.request("marking_failures.resolve", Arrays.asList(markingFailureId), params, options);
    }
  }

  /** The `marking_stats` operations. */
  public static final class MarkingStats {
    private final Core core;

    MarkingStats(Core core) {
      this.core = core;
    }

    /** Read marking statistics: GET /v1/marking/stats, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("marking_stats.get", Arrays.asList(), params, options);
    }
  }

  /** The `markings` operations. */
  public static final class Markings {
    private final Core core;

    Markings(Core core) {
      this.core = core;
    }

    /** Mark a file: POST /v1/markings, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("markings.create", Arrays.asList(), params, options);
    }
  }

  /** The `mcp_server` operations. */
  public static final class McpServer {
    private final Core core;

    McpServer(Core core) {
      this.core = core;
    }

    /** Read the MCP server's connection: GET /v1/mcp_server, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("mcp_server.get", Arrays.asList(), params, options);
    }
  }

  /** The `member_listing` operations. */
  public static final class MemberListing {
    private final Core core;

    MemberListing(Core core) {
      this.core = core;
    }

    /** Read the member listing: GET /v1/member_listing, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.get", Arrays.asList(), params, options);
    }

    /** Publish the listing: POST /v1/member_listing/publish, params in the body. */
    public Object publish() {
      return publish(null, null);
    }

    public Object publish(Map<String, ?> params) {
      return publish(params, null);
    }

    public Object publish(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.publish", Arrays.asList(), params, options);
    }

    /** Submit the listing: POST /v1/member_listing/submit, params in the body. */
    public Object submit() {
      return submit(null, null);
    }

    public Object submit(Map<String, ?> params) {
      return submit(params, null);
    }

    public Object submit(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.submit", Arrays.asList(), params, options);
    }

    /** Unpublish the listing: POST /v1/member_listing/unpublish, params in the body. */
    public Object unpublish() {
      return unpublish(null, null);
    }

    public Object unpublish(Map<String, ?> params) {
      return unpublish(params, null);
    }

    public Object unpublish(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.unpublish", Arrays.asList(), params, options);
    }

    /** Change the member listing: PATCH /v1/member_listing, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.update", Arrays.asList(), params, options);
    }

    /** Withdraw from review: POST /v1/member_listing/withdraw, params in the body. */
    public Object withdraw() {
      return withdraw(null, null);
    }

    public Object withdraw(Map<String, ?> params) {
      return withdraw(params, null);
    }

    public Object withdraw(Map<String, ?> params, RequestOptions options) {
      return core.request("member_listing.withdraw", Arrays.asList(), params, options);
    }
  }

  /** The `member_sign_ins` operations. */
  public static final class MemberSignIns {
    private final Core core;

    MemberSignIns(Core core) {
      this.core = core;
    }

    /** List how members sign in: GET /v1/members/sign_ins, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("member_sign_ins.list", Arrays.asList(), params, options);
    }
  }

  /** The `members` operations. */
  public static final class Members {
    private final Core core;

    Members(Core core) {
      this.core = core;
    }

    /** Get a member listing: GET /v1/public/members/{slug}, params in the query. */
    public Object get(String slug) {
      return get(slug, null, null);
    }

    public Object get(String slug, Map<String, ?> params) {
      return get(slug, params, null);
    }

    public Object get(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("members.get", Arrays.asList(slug), params, options);
    }

    /** List the member directory: GET /v1/public/members, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("members.list", Arrays.asList(), params, options);
    }
  }

  /** The `overview` operations. */
  public static final class Overview {
    private final Core core;

    Overview(Core core) {
      this.core = core;
    }

    /** Read the overview: GET /v1/overview, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("overview.get", Arrays.asList(), params, options);
    }
  }

  /** The `partner_brand` operations. */
  public static final class PartnerBrand {
    private final Core core;

    PartnerBrand(Core core) {
      this.core = core;
    }

    /** Read your brand and contract: GET /v1/partner/brand, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("partner_brand.get", Arrays.asList(), params, options);
    }

    /** Set your brand: PATCH /v1/partner/brand, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("partner_brand.update", Arrays.asList(), params, options);
    }
  }

  /** The `partner_revenue_share` operations. */
  public static final class PartnerRevenueShare {
    private final Core core;

    PartnerRevenueShare(Core core) {
      this.core = core;
    }

    /** Read your revenue share: GET /v1/partner/revenue_share, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("partner_revenue_share.get", Arrays.asList(), params, options);
    }

    /** Download a statement: GET /v1/partner/revenue_share/{period}/statement, params in the query. */
    public Object statement(String period) {
      return statement(period, null, null);
    }

    public Object statement(String period, Map<String, ?> params) {
      return statement(period, params, null);
    }

    public Object statement(String period, Map<String, ?> params, RequestOptions options) {
      return core.request("partner_revenue_share.statement", Arrays.asList(period), params, options);
    }
  }

  /** The `partner_workspaces` operations. */
  public static final class PartnerWorkspaces {
    private final Core core;

    PartnerWorkspaces(Core core) {
      this.core = core;
    }

    /** Add an end customer: POST /v1/partner/workspaces, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("partner_workspaces.create", Arrays.asList(), params, options);
    }

    /** Read an end customer: GET /v1/partner/workspaces/{workspace_id}, params in the query. */
    public Object get(String workspaceId) {
      return get(workspaceId, null, null);
    }

    public Object get(String workspaceId, Map<String, ?> params) {
      return get(workspaceId, params, null);
    }

    public Object get(String workspaceId, Map<String, ?> params, RequestOptions options) {
      return core.request("partner_workspaces.get", Arrays.asList(workspaceId), params, options);
    }

    /** List your end customers: GET /v1/partner/workspaces, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("partner_workspaces.list", Arrays.asList(), params, options);
    }

    /** Resume an end customer: POST /v1/partner/workspaces/{workspace_id}/resume, params in the body. */
    public Object resume(String workspaceId) {
      return resume(workspaceId, null, null);
    }

    public Object resume(String workspaceId, Map<String, ?> params) {
      return resume(workspaceId, params, null);
    }

    public Object resume(String workspaceId, Map<String, ?> params, RequestOptions options) {
      return core.request("partner_workspaces.resume", Arrays.asList(workspaceId), params, options);
    }

    /** Suspend an end customer: POST /v1/partner/workspaces/{workspace_id}/suspend, params in the body. */
    public Object suspend(String workspaceId) {
      return suspend(workspaceId, null, null);
    }

    public Object suspend(String workspaceId, Map<String, ?> params) {
      return suspend(workspaceId, params, null);
    }

    public Object suspend(String workspaceId, Map<String, ?> params, RequestOptions options) {
      return core.request("partner_workspaces.suspend", Arrays.asList(workspaceId), params, options);
    }
  }

  /** The `plan` operations. */
  public static final class Plan {
    private final Core core;

    Plan(Core core) {
      this.core = core;
    }

    /** Change the plan: POST /v1/billing/plan, params in the body. */
    public Object change() {
      return change(null, null);
    }

    public Object change(Map<String, ?> params) {
      return change(params, null);
    }

    public Object change(Map<String, ?> params, RequestOptions options) {
      return core.request("plan.change", Arrays.asList(), params, options);
    }

    /** Preview a plan change: GET /v1/billing/plan/preview, params in the query. */
    public Object preview() {
      return preview(null, null);
    }

    public Object preview(Map<String, ?> params) {
      return preview(params, null);
    }

    public Object preview(Map<String, ?> params, RequestOptions options) {
      return core.request("plan.preview", Arrays.asList(), params, options);
    }
  }

  /** The `plans` operations. */
  public static final class Plans {
    private final Core core;

    Plans(Core core) {
      this.core = core;
    }

    /** List the plans and prices: GET /v1/plans, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("plans.list", Arrays.asList(), params, options);
    }
  }

  /** The `plugin_keys` operations. */
  public static final class PluginKeys {
    private final Core core;

    PluginKeys(Core core) {
      this.core = core;
    }

    /** Create a plugin key: POST /v1/plugin_keys, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("plugin_keys.create", Arrays.asList(), params, options);
    }

    /** List plugin keys: GET /v1/plugin_keys, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("plugin_keys.list", Arrays.asList(), params, options);
    }

    /** Revoke a plugin key: POST /v1/plugin_keys/{plugin_key_id}/revoke, params in the body. */
    public Object revoke(String pluginKeyId) {
      return revoke(pluginKeyId, null, null);
    }

    public Object revoke(String pluginKeyId, Map<String, ?> params) {
      return revoke(pluginKeyId, params, null);
    }

    public Object revoke(String pluginKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("plugin_keys.revoke", Arrays.asList(pluginKeyId), params, options);
    }

    /** Roll a plugin key: POST /v1/plugin_keys/{plugin_key_id}/roll, params in the body. */
    public Object roll(String pluginKeyId) {
      return roll(pluginKeyId, null, null);
    }

    public Object roll(String pluginKeyId, Map<String, ?> params) {
      return roll(pluginKeyId, params, null);
    }

    public Object roll(String pluginKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("plugin_keys.roll", Arrays.asList(pluginKeyId), params, options);
    }
  }

  /** The `policies` operations. */
  public static final class Policies {
    private final Core core;

    Policies(Core core) {
      this.core = core;
    }

    /** Compare two policy versions: GET /v1/systems/{system}/policies/compare, params in the query. */
    public Object compare(String system) {
      return compare(system, null, null);
    }

    public Object compare(String system, Map<String, ?> params) {
      return compare(system, params, null);
    }

    public Object compare(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.compare", Arrays.asList(system), params, options);
    }

    /** Draft a policy: POST /v1/systems/{system}/policies, params in the body. */
    public Object create(String system) {
      return create(system, null, null);
    }

    public Object create(String system, Map<String, ?> params) {
      return create(system, params, null);
    }

    public Object create(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.create", Arrays.asList(system), params, options);
    }

    /** Discard a policy draft: DELETE /v1/policies/{policy_id}, params in the query. */
    public Object discard(String policyId) {
      return discard(policyId, null, null);
    }

    public Object discard(String policyId, Map<String, ?> params) {
      return discard(policyId, params, null);
    }

    public Object discard(String policyId, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.discard", Arrays.asList(policyId), params, options);
    }

    /** Get a policy version: GET /v1/policies/{policie_id}, params in the query. */
    public Object get(String policieId) {
      return get(policieId, null, null);
    }

    public Object get(String policieId, Map<String, ?> params) {
      return get(policieId, params, null);
    }

    public Object get(String policieId, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.get", Arrays.asList(policieId), params, options);
    }

    /** List a system's policies: GET /v1/systems/{system}/policies, params in the query. */
    public Object list(String system) {
      return list(system, null, null);
    }

    public Object list(String system, Map<String, ?> params) {
      return list(system, params, null);
    }

    public Object list(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.list", Arrays.asList(system), params, options);
    }

    /** Publish a policy: POST /v1/policies/{policy_id}/publish, params in the body. */
    public Object publish(String policyId) {
      return publish(policyId, null, null);
    }

    public Object publish(String policyId, Map<String, ?> params) {
      return publish(policyId, params, null);
    }

    public Object publish(String policyId, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.publish", Arrays.asList(policyId), params, options);
    }

    /** Edit a policy draft: PATCH /v1/policies/{policy_id}, params in the body. */
    public Object update(String policyId) {
      return update(policyId, null, null);
    }

    public Object update(String policyId, Map<String, ?> params) {
      return update(policyId, params, null);
    }

    public Object update(String policyId, Map<String, ?> params, RequestOptions options) {
      return core.request("policies.update", Arrays.asList(policyId), params, options);
    }
  }

  /** The `public_verifications` operations. */
  public static final class PublicVerifications {
    private final Core core;

    PublicVerifications(Core core) {
      this.core = core;
    }

    /** Check a file: POST /v1/public/verifications, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("public_verifications.create", Arrays.asList(), params, options);
    }

    /** Report a wrong result: POST /v1/public/verifications/{verification_id}/feedback, params in the body. */
    public Object feedback(String verificationId) {
      return feedback(verificationId, null, null);
    }

    public Object feedback(String verificationId, Map<String, ?> params) {
      return feedback(verificationId, params, null);
    }

    public Object feedback(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("public_verifications.feedback", Arrays.asList(verificationId), params, options);
    }

    /** Get a signed result: GET /v1/public/verifications/{verification_id}/result, params in the query. */
    public Object result(String verificationId) {
      return result(verificationId, null, null);
    }

    public Object result(String verificationId, Map<String, ?> params) {
      return result(verificationId, params, null);
    }

    public Object result(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("public_verifications.result", Arrays.asList(verificationId), params, options);
    }
  }

  /** The `public_verify_pages` operations. */
  public static final class PublicVerifyPages {
    private final Core core;

    PublicVerifyPages(Core core) {
      this.core = core;
    }

    /** Read a verify page: GET /v1/public/verify_pages/{slug}, params in the query. */
    public Object get(String slug) {
      return get(slug, null, null);
    }

    public Object get(String slug, Map<String, ?> params) {
      return get(slug, params, null);
    }

    public Object get(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("public_verify_pages.get", Arrays.asList(slug), params, options);
    }
  }

  /** The `realtime` operations. */
  public static final class Realtime {
    private final Core core;

    Realtime(Core core) {
      this.core = core;
    }

    /** Mint a realtime token: POST /v1/realtime/tokens, params in the body. */
    public Object createToken() {
      return createToken(null, null);
    }

    public Object createToken(Map<String, ?> params) {
      return createToken(params, null);
    }

    public Object createToken(Map<String, ?> params, RequestOptions options) {
      return core.request("realtime.create_token", Arrays.asList(), params, options);
    }
  }

  /** The `receipts` operations. */
  public static final class Receipts {
    private final Core core;

    Receipts(Core core) {
      this.core = core;
    }

    /** Download a receipt: GET /v1/receipts/{receipt_id}/file, params in the query. */
    public Object download(String receiptId) {
      return download(receiptId, null, null);
    }

    public Object download(String receiptId, Map<String, ?> params) {
      return download(receiptId, params, null);
    }

    public Object download(String receiptId, Map<String, ?> params, RequestOptions options) {
      return core.request("receipts.download", Arrays.asList(receiptId), params, options);
    }

    /** Get a receipt: GET /v1/receipts/{receipt_id}, params in the query. */
    public Object get(String receiptId) {
      return get(receiptId, null, null);
    }

    public Object get(String receiptId, Map<String, ?> params) {
      return get(receiptId, params, null);
    }

    public Object get(String receiptId, Map<String, ?> params, RequestOptions options) {
      return core.request("receipts.get", Arrays.asList(receiptId), params, options);
    }

    /** List receipts: GET /v1/receipts, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("receipts.list", Arrays.asList(), params, options);
    }
  }

  /** The `recover` operations. */
  public static final class Recover {
    private final Core core;

    Recover(Core core) {
      this.core = core;
    }

    /** List the soft binding algorithms: GET /c2pa/softbinding/services/supportedAlgorithms, params in the query. */
    public Object algorithms() {
      return algorithms(null, null);
    }

    public Object algorithms(Map<String, ?> params) {
      return algorithms(params, null);
    }

    public Object algorithms(Map<String, ?> params, RequestOptions options) {
      return core.request("recover.algorithms", Arrays.asList(), params, options);
    }

    /** Recover a credential from a binding: POST /c2pa/softbinding/matches/byBinding, params in the body. */
    public Object byBinding() {
      return byBinding(null, null);
    }

    public Object byBinding(Map<String, ?> params) {
      return byBinding(params, null);
    }

    public Object byBinding(Map<String, ?> params, RequestOptions options) {
      return core.request("recover.by_binding", Arrays.asList(), params, options);
    }

    /** Find manifests by a soft binding value: GET /c2pa/softbinding/matches/byBinding, params in the query. */
    public Object byBindingQuery() {
      return byBindingQuery(null, null);
    }

    public Object byBindingQuery(Map<String, ?> params) {
      return byBindingQuery(params, null);
    }

    public Object byBindingQuery(Map<String, ?> params, RequestOptions options) {
      return core.request("recover.by_binding_query", Arrays.asList(), params, options);
    }

    /** Recover a credential from a file: POST /c2pa/softbinding/matches/byContent, params in the body. */
    public Object byContent() {
      return byContent(null, null);
    }

    public Object byContent(Map<String, ?> params) {
      return byContent(params, null);
    }

    public Object byContent(Map<String, ?> params, RequestOptions options) {
      return core.request("recover.by_content", Arrays.asList(), params, options);
    }

    /** Get a recovered manifest: GET /c2pa/softbinding/manifests/{manifestId}, params in the query. */
    public Object manifest(String manifestId) {
      return manifest(manifestId, null, null);
    }

    public Object manifest(String manifestId, Map<String, ?> params) {
      return manifest(manifestId, params, null);
    }

    public Object manifest(String manifestId, Map<String, ?> params, RequestOptions options) {
      return core.request("recover.manifest", Arrays.asList(manifestId), params, options);
    }
  }

  /** The `renewal_agents` operations. */
  public static final class RenewalAgents {
    private final Core core;

    RenewalAgents(Core core) {
      this.core = core;
    }

    /** List renewal daemons: GET /v1/renewal_agents, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("renewal_agents.list", Arrays.asList(), params, options);
    }
  }

  /** The `route_reports` operations. */
  public static final class RouteReports {
    private final Core core;

    RouteReports(Core core) {
      this.core = core;
    }

    /** Report a route's day: POST /v1/routes/{route_id}/reports, params in the body. */
    public Object create(String routeId) {
      return create(routeId, null, null);
    }

    public Object create(String routeId, Map<String, ?> params) {
      return create(routeId, params, null);
    }

    public Object create(String routeId, Map<String, ?> params, RequestOptions options) {
      return core.request("route_reports.create", Arrays.asList(routeId), params, options);
    }
  }

  /** The `routes` operations. */
  public static final class Routes {
    private final Core core;

    Routes(Core core) {
      this.core = core;
    }

    /** Read a capability record: GET /v1/public/routes/{workspace}, params in the query. */
    public Object capabilityRecord(String workspace) {
      return capabilityRecord(workspace, null, null);
    }

    public Object capabilityRecord(String workspace, Map<String, ?> params) {
      return capabilityRecord(workspace, params, null);
    }

    public Object capabilityRecord(String workspace, Map<String, ?> params, RequestOptions options) {
      return core.request("routes.capability_record", Arrays.asList(workspace), params, options);
    }

    /** Add a route: POST /v1/routes, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("routes.create", Arrays.asList(), params, options);
    }

    /** Remove a route: DELETE /v1/routes/{route_id}, params in the query. */
    public Object delete(String routeId) {
      return delete(routeId, null, null);
    }

    public Object delete(String routeId, Map<String, ?> params) {
      return delete(routeId, params, null);
    }

    public Object delete(String routeId, Map<String, ?> params, RequestOptions options) {
      return core.request("routes.delete", Arrays.asList(routeId), params, options);
    }

    /** Find eligible routes: GET /v1/routes/eligible, params in the query. */
    public Object eligible() {
      return eligible(null, null);
    }

    public Object eligible(Map<String, ?> params) {
      return eligible(params, null);
    }

    public Object eligible(Map<String, ?> params, RequestOptions options) {
      return core.request("routes.eligible", Arrays.asList(), params, options);
    }

    /** Export routes: GET /v1/routes/export, params in the query. */
    public Object export() {
      return export(null, null);
    }

    public Object export(Map<String, ?> params) {
      return export(params, null);
    }

    public Object export(Map<String, ?> params, RequestOptions options) {
      return core.request("routes.export", Arrays.asList(), params, options);
    }

    /** Get a route: GET /v1/routes/{route_id}, params in the query. */
    public Object get(String routeId) {
      return get(routeId, null, null);
    }

    public Object get(String routeId, Map<String, ?> params) {
      return get(routeId, params, null);
    }

    public Object get(String routeId, Map<String, ?> params, RequestOptions options) {
      return core.request("routes.get", Arrays.asList(routeId), params, options);
    }

    /** Import routes: POST /v1/routes/import, params in the body. */
    public Object import_() {
      return import_(null, null);
    }

    public Object import_(Map<String, ?> params) {
      return import_(params, null);
    }

    public Object import_(Map<String, ?> params, RequestOptions options) {
      return core.request("routes.import", Arrays.asList(), params, options);
    }

    /** List routes: GET /v1/routes, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("routes.list", Arrays.asList(), params, options);
    }

    /** Change a route: PATCH /v1/routes/{route_id}, params in the body. */
    public Object update(String routeId) {
      return update(routeId, null, null);
    }

    public Object update(String routeId, Map<String, ?> params) {
      return update(routeId, params, null);
    }

    public Object update(String routeId, Map<String, ?> params, RequestOptions options) {
      return core.request("routes.update", Arrays.asList(routeId), params, options);
    }

    /** Verify a route: POST /v1/routes/{route_id}/verify, params in the body. */
    public Object verify(String routeId) {
      return verify(routeId, null, null);
    }

    public Object verify(String routeId, Map<String, ?> params) {
      return verify(routeId, params, null);
    }

    public Object verify(String routeId, Map<String, ?> params, RequestOptions options) {
      return core.request("routes.verify", Arrays.asList(routeId), params, options);
    }
  }

  /** The `sales_meetings` operations. */
  public static final class SalesMeetings {
    private final Core core;

    SalesMeetings(Core core) {
      this.core = core;
    }

    /** List meetings with sales: GET /v1/sales_meetings, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("sales_meetings.list", Arrays.asList(), params, options);
    }

    /** List times to meet sales: GET /v1/sales_meetings/slots, params in the query. */
    public Object slots() {
      return slots(null, null);
    }

    public Object slots(Map<String, ?> params) {
      return slots(params, null);
    }

    public Object slots(Map<String, ?> params, RequestOptions options) {
      return core.request("sales_meetings.slots", Arrays.asList(), params, options);
    }
  }

  /** The `search` operations. */
  public static final class Search {
    private final Core core;

    Search(Core core) {
      this.core = core;
    }

    /** Search the workspace: GET /v1/search, params in the query. */
    public Object query() {
      return query(null, null);
    }

    public Object query(Map<String, ?> params) {
      return query(params, null);
    }

    public Object query(Map<String, ?> params, RequestOptions options) {
      return core.request("search.query", Arrays.asList(), params, options);
    }
  }

  /** The `settings_certificates` operations. */
  public static final class SettingsCertificates {
    private final Core core;

    SettingsCertificates(Core core) {
      this.core = core;
    }

    /** Read the certificate settings: GET /v1/settings/certificates, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_certificates.get", Arrays.asList(), params, options);
    }

    /** Change the certificate settings: PATCH /v1/settings/certificates, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_certificates.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_classify` operations. */
  public static final class SettingsClassify {
    private final Core core;

    SettingsClassify(Core core) {
      this.core = core;
    }

    /** Read the classifier defaults: GET /v1/settings/classify, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_classify.get", Arrays.asList(), params, options);
    }

    /** Change the classifier defaults: PATCH /v1/settings/classify, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_classify.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_data` operations. */
  public static final class SettingsData {
    private final Core core;

    SettingsData(Core core) {
      this.core = core;
    }

    /** Read the data settings: GET /v1/settings/data, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_data.get", Arrays.asList(), params, options);
    }
  }

  /** The `settings_disclose` operations. */
  public static final class SettingsDisclose {
    private final Core core;

    SettingsDisclose(Core core) {
      this.core = core;
    }

    /** Read the disclosure defaults: GET /v1/settings/disclose, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_disclose.get", Arrays.asList(), params, options);
    }

    /** Change the disclosure defaults: PATCH /v1/settings/disclose, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_disclose.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_documents` operations. */
  public static final class SettingsDocuments {
    private final Core core;

    SettingsDocuments(Core core) {
      this.core = core;
    }

    /** Read the document signing settings: GET /v1/settings/documents, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_documents.get", Arrays.asList(), params, options);
    }

    /** Change the document signing settings: PATCH /v1/settings/documents, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_documents.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_general` operations. */
  public static final class SettingsGeneral {
    private final Core core;

    SettingsGeneral(Core core) {
      this.core = core;
    }

    /** Read the general settings: GET /v1/settings/general, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_general.get", Arrays.asList(), params, options);
    }
  }

  /** The `settings_marking` operations. */
  public static final class SettingsMarking {
    private final Core core;

    SettingsMarking(Core core) {
      this.core = core;
    }

    /** Read the marking defaults: GET /v1/settings/marking, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_marking.get", Arrays.asList(), params, options);
    }

    /** Change the marking defaults: PATCH /v1/settings/marking, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_marking.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_notifications` operations. */
  public static final class SettingsNotifications {
    private final Core core;

    SettingsNotifications(Core core) {
      this.core = core;
    }

    /** Read the notice defaults: GET /v1/settings/notifications, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_notifications.get", Arrays.asList(), params, options);
    }

    /** Change a notice default: PATCH /v1/settings/notifications, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_notifications.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_security` operations. */
  public static final class SettingsSecurity {
    private final Core core;

    SettingsSecurity(Core core) {
      this.core = core;
    }

    /** Read the sign-in settings: GET /v1/settings/security, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_security.get", Arrays.asList(), params, options);
    }

    /** Test single sign-on: POST /v1/settings/security/test, params in the body. */
    public Object test() {
      return test(null, null);
    }

    public Object test(Map<String, ?> params) {
      return test(params, null);
    }

    public Object test(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_security.test", Arrays.asList(), params, options);
    }

    /** Change the sign-in settings: PATCH /v1/settings/security, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_security.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_uses` operations. */
  public static final class SettingsUses {
    private final Core core;

    SettingsUses(Core core) {
      this.core = core;
    }

    /** Read the workspace's uses: GET /v1/settings/uses, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_uses.get", Arrays.asList(), params, options);
    }

    /** Change the workspace's uses: PATCH /v1/settings/uses, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_uses.update", Arrays.asList(), params, options);
    }
  }

  /** The `settings_verify_pages` operations. */
  public static final class SettingsVerifyPages {
    private final Core core;

    SettingsVerifyPages(Core core) {
      this.core = core;
    }

    /** Read the verify page defaults: GET /v1/settings/verify_pages, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_verify_pages.get", Arrays.asList(), params, options);
    }

    /** Change the verify page defaults: PATCH /v1/settings/verify_pages, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("settings_verify_pages.update", Arrays.asList(), params, options);
    }
  }

  /** The `setup` operations. */
  public static final class Setup {
    private final Core core;

    Setup(Core core) {
      this.core = core;
    }

    /** Answer a setup step: PATCH /v1/setup, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("setup.update", Arrays.asList(), params, options);
    }
  }

  /** The `setup_steps` operations. */
  public static final class SetupSteps {
    private final Core core;

    SetupSteps(Core core) {
      this.core = core;
    }

    /** Dismiss a setup step: POST /v1/overview/setup/{step}/dismiss, params in the body. */
    public Object dismiss(String step) {
      return dismiss(step, null, null);
    }

    public Object dismiss(String step, Map<String, ?> params) {
      return dismiss(step, params, null);
    }

    public Object dismiss(String step, Map<String, ?> params, RequestOptions options) {
      return core.request("setup_steps.dismiss", Arrays.asList(step), params, options);
    }

    /** Bring back a setup step: POST /v1/overview/setup/{step}/restore, params in the body. */
    public Object restore(String step) {
      return restore(step, null, null);
    }

    public Object restore(String step, Map<String, ?> params) {
      return restore(step, params, null);
    }

    public Object restore(String step, Map<String, ?> params, RequestOptions options) {
      return core.request("setup_steps.restore", Arrays.asList(step), params, options);
    }
  }

  /** The `shared_results` operations. */
  public static final class SharedResults {
    private final Core core;

    SharedResults(Core core) {
      this.core = core;
    }

    /** Read a shared result: GET /v1/public/shared_results/{slug}, params in the query. */
    public Object get(String slug) {
      return get(slug, null, null);
    }

    public Object get(String slug, Map<String, ?> params) {
      return get(slug, params, null);
    }

    public Object get(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("shared_results.get", Arrays.asList(slug), params, options);
    }
  }

  /** The `signatures` operations. */
  public static final class Signatures {
    private final Core core;

    Signatures(Core core) {
      this.core = core;
    }

    /** Sign a digest: POST /v1/signatures, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("signatures.create", Arrays.asList(), params, options);
    }
  }

  /** The `signed_documents` operations. */
  public static final class SignedDocuments {
    private final Core core;

    SignedDocuments(Core core) {
      this.core = core;
    }

    /** Read a signed document: GET /v1/signed_documents/{signed_document_id}, params in the query. */
    public Object get(String signedDocumentId) {
      return get(signedDocumentId, null, null);
    }

    public Object get(String signedDocumentId, Map<String, ?> params) {
      return get(signedDocumentId, params, null);
    }

    public Object get(String signedDocumentId, Map<String, ?> params, RequestOptions options) {
      return core.request("signed_documents.get", Arrays.asList(signedDocumentId), params, options);
    }
  }

  /** The `signing_log` operations. */
  public static final class SigningLog {
    private final Core core;

    SigningLog(Core core) {
      this.core = core;
    }

    /** Export the signing log: GET /v1/signing_log/export, params in the query. */
    public Object export() {
      return export(null, null);
    }

    public Object export(Map<String, ?> params) {
      return export(params, null);
    }

    public Object export(Map<String, ?> params, RequestOptions options) {
      return core.request("signing_log.export", Arrays.asList(), params, options);
    }

    /** Read the signing log: GET /v1/signing_log, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("signing_log.list", Arrays.asList(), params, options);
    }
  }

  /** The `signups` operations. */
  public static final class Signups {
    private final Core core;

    Signups(Core core) {
      this.core = core;
    }

    /** Sign up: POST /v1/signups, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("signups.create", Arrays.asList(), params, options);
    }

    /** Verify a sign-up: POST /v1/signups/{signup_id}/verify, params in the body. */
    public Object verify(String signupId) {
      return verify(signupId, null, null);
    }

    public Object verify(String signupId, Map<String, ?> params) {
      return verify(signupId, params, null);
    }

    public Object verify(String signupId, Map<String, ?> params, RequestOptions options) {
      return core.request("signups.verify", Arrays.asList(signupId), params, options);
    }
  }

  /** The `sso` operations. */
  public static final class Sso {
    private final Core core;

    Sso(Core core) {
      this.core = core;
    }

    /** Find how an email signs in: GET /v1/sso/discover, params in the query. */
    public Object discover() {
      return discover(null, null);
    }

    public Object discover(Map<String, ?> params) {
      return discover(params, null);
    }

    public Object discover(Map<String, ?> params, RequestOptions options) {
      return core.request("sso.discover", Arrays.asList(), params, options);
    }

    /** Sign in with single sign-on: POST /v1/sso/start, params in the body. */
    public Object start() {
      return start(null, null);
    }

    public Object start(Map<String, ?> params) {
      return start(params, null);
    }

    public Object start(Map<String, ?> params, RequestOptions options) {
      return core.request("sso.start", Arrays.asList(), params, options);
    }
  }

  /** The `sso_sign_ins` operations. */
  public static final class SsoSignIns {
    private final Core core;

    SsoSignIns(Core core) {
      this.core = core;
    }

    /** List single sign-on attempts: GET /v1/settings/security/sign_ins, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("sso_sign_ins.list", Arrays.asList(), params, options);
    }
  }

  /** The `support_tickets` operations. */
  public static final class SupportTickets {
    private final Core core;

    SupportTickets(Core core) {
      this.core = core;
    }

    /** Open a support ticket: POST /v1/support/tickets, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("support_tickets.create", Arrays.asList(), params, options);
    }

    /** List your support tickets: GET /v1/support/tickets, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("support_tickets.list", Arrays.asList(), params, options);
    }
  }

  /** The `systems` operations. */
  public static final class Systems {
    private final Core core;

    Systems(Core core) {
      this.core = core;
    }

    /** Create a system: POST /v1/systems, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("systems.create", Arrays.asList(), params, options);
    }

    /** Get a system: GET /v1/systems/{system_id}, params in the query. */
    public Object get(String systemId) {
      return get(systemId, null, null);
    }

    public Object get(String systemId, Map<String, ?> params) {
      return get(systemId, params, null);
    }

    public Object get(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("systems.get", Arrays.asList(systemId), params, options);
    }

    /** List systems: GET /v1/systems, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("systems.list", Arrays.asList(), params, options);
    }

    /** Retire a system: POST /v1/systems/{system_id}/retire, params in the body. */
    public Object retire(String systemId) {
      return retire(systemId, null, null);
    }

    public Object retire(String systemId, Map<String, ?> params) {
      return retire(systemId, params, null);
    }

    public Object retire(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("systems.retire", Arrays.asList(systemId), params, options);
    }

    /** Submit a system for validation: POST /v1/systems/{system_id}/submit_validation, params in the body. */
    public Object submitValidation(String systemId) {
      return submitValidation(systemId, null, null);
    }

    public Object submitValidation(String systemId, Map<String, ?> params) {
      return submitValidation(systemId, params, null);
    }

    public Object submitValidation(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("systems.submit_validation", Arrays.asList(systemId), params, options);
    }

    /** Change a system: PATCH /v1/systems/{system_id}, params in the body. */
    public Object update(String systemId) {
      return update(systemId, null, null);
    }

    public Object update(String systemId, Map<String, ?> params) {
      return update(systemId, params, null);
    }

    public Object update(String systemId, Map<String, ?> params, RequestOptions options) {
      return core.request("systems.update", Arrays.asList(systemId), params, options);
    }
  }

  /** The `test_runs` operations. */
  public static final class TestRuns {
    private final Core core;

    TestRuns(Core core) {
      this.core = core;
    }

    /** Start a test run: POST /v1/systems/{system}/test_runs, params in the body. */
    public Object create(String system) {
      return create(system, null, null);
    }

    public Object create(String system, Map<String, ?> params) {
      return create(system, params, null);
    }

    public Object create(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("test_runs.create", Arrays.asList(system), params, options);
    }

    /** Get a test run: GET /v1/test_runs/{test_run_id}, params in the query. */
    public Object get(String testRunId) {
      return get(testRunId, null, null);
    }

    public Object get(String testRunId, Map<String, ?> params) {
      return get(testRunId, params, null);
    }

    public Object get(String testRunId, Map<String, ?> params, RequestOptions options) {
      return core.request("test_runs.get", Arrays.asList(testRunId), params, options);
    }

    /** List test runs: GET /v1/systems/{system}/test_runs, params in the query. */
    public Object list(String system) {
      return list(system, null, null);
    }

    public Object list(String system, Map<String, ?> params) {
      return list(system, params, null);
    }

    public Object list(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("test_runs.list", Arrays.asList(system), params, options);
    }
  }

  /** The `test_triggers` operations. */
  public static final class TestTriggers {
    private final Core core;

    TestTriggers(Core core) {
      this.core = core;
    }

    /** Trigger a sample event: POST /v1/test_triggers, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("test_triggers.create", Arrays.asList(), params, options);
    }
  }

  /** The `timestamp_authority` operations. */
  public static final class TimestampAuthority {
    private final Core core;

    TimestampAuthority(Core core) {
      this.core = core;
    }

    /** Read the timestamp endpoint: GET /v1/timestamp_authority, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("timestamp_authority.get", Arrays.asList(), params, options);
    }
  }

  /** The `timestamps` operations. */
  public static final class Timestamps {
    private final Core core;

    Timestamps(Core core) {
      this.core = core;
    }

    /** Timestamp a hash: a classical token, a post-quantum one, or both: POST /v1/timestamps, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("timestamps.create", Arrays.asList(), params, options);
    }

    /** Get a timestamp: GET /v1/timestamps/{timestamp_id}, params in the query. */
    public Object get(String timestampId) {
      return get(timestampId, null, null);
    }

    public Object get(String timestampId, Map<String, ?> params) {
      return get(timestampId, params, null);
    }

    public Object get(String timestampId, Map<String, ?> params, RequestOptions options) {
      return core.request("timestamps.get", Arrays.asList(timestampId), params, options);
    }

    /** List timestamps: GET /v1/timestamps, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("timestamps.list", Arrays.asList(), params, options);
    }

    /** Download a timestamp token: GET /v1/timestamps/{timestamp_id}/token, params in the query. */
    public Object token(String timestampId) {
      return token(timestampId, null, null);
    }

    public Object token(String timestampId, Map<String, ?> params) {
      return token(timestampId, params, null);
    }

    public Object token(String timestampId, Map<String, ?> params, RequestOptions options) {
      return core.request("timestamps.token", Arrays.asList(timestampId), params, options);
    }

    /** Verify a timestamp token against widar's roots: POST /v1/timestamps/verify, params in the body. */
    public Object verify() {
      return verify(null, null);
    }

    public Object verify(Map<String, ?> params) {
      return verify(params, null);
    }

    public Object verify(Map<String, ?> params, RequestOptions options) {
      return core.request("timestamps.verify", Arrays.asList(), params, options);
    }
  }

  /** The `trust_page` operations. */
  public static final class TrustPage {
    private final Core core;

    TrustPage(Core core) {
      this.core = core;
    }

    /** Read the trust page: GET /v1/trust_page, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("trust_page.get", Arrays.asList(), params, options);
    }

    /** Publish the trust page: POST /v1/trust_page/publish, params in the body. */
    public Object publish() {
      return publish(null, null);
    }

    public Object publish(Map<String, ?> params) {
      return publish(params, null);
    }

    public Object publish(Map<String, ?> params, RequestOptions options) {
      return core.request("trust_page.publish", Arrays.asList(), params, options);
    }

    /** Unpublish the trust page: POST /v1/trust_page/unpublish, params in the body. */
    public Object unpublish() {
      return unpublish(null, null);
    }

    public Object unpublish(Map<String, ?> params) {
      return unpublish(params, null);
    }

    public Object unpublish(Map<String, ?> params, RequestOptions options) {
      return core.request("trust_page.unpublish", Arrays.asList(), params, options);
    }

    /** Change the trust page: PATCH /v1/trust_page, params in the body. */
    public Object update() {
      return update(null, null);
    }

    public Object update(Map<String, ?> params) {
      return update(params, null);
    }

    public Object update(Map<String, ?> params, RequestOptions options) {
      return core.request("trust_page.update", Arrays.asList(), params, options);
    }
  }

  /** The `trust_pages` operations. */
  public static final class TrustPages {
    private final Core core;

    TrustPages(Core core) {
      this.core = core;
    }

    /** Read a trust page: GET /v1/public/trust_pages/{slug}, params in the query. */
    public Object get(String slug) {
      return get(slug, null, null);
    }

    public Object get(String slug, Map<String, ?> params) {
      return get(slug, params, null);
    }

    public Object get(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("trust_pages.get", Arrays.asList(slug), params, options);
    }
  }

  /** The `tsa_certificates` operations. */
  public static final class TsaCertificates {
    private final Core core;

    TsaCertificates(Core core) {
      this.core = core;
    }

    /** List the TSA certificates: GET /v1/tsa_certificates, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("tsa_certificates.list", Arrays.asList(), params, options);
    }
  }

  /** The `tsa_credentials` operations. */
  public static final class TsaCredentials {
    private final Core core;

    TsaCredentials(Core core) {
      this.core = core;
    }

    /** Create a TSA credential: POST /v1/tsa_credentials, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("tsa_credentials.create", Arrays.asList(), params, options);
    }

    /** List TSA credentials: GET /v1/tsa_credentials, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("tsa_credentials.list", Arrays.asList(), params, options);
    }

    /** Revoke a TSA credential: POST /v1/tsa_credentials/{tsa_credential_id}/revoke, params in the body. */
    public Object revoke(String tsaCredentialId) {
      return revoke(tsaCredentialId, null, null);
    }

    public Object revoke(String tsaCredentialId, Map<String, ?> params) {
      return revoke(tsaCredentialId, params, null);
    }

    public Object revoke(String tsaCredentialId, Map<String, ?> params, RequestOptions options) {
      return core.request("tsa_credentials.revoke", Arrays.asList(tsaCredentialId), params, options);
    }
  }

  /** The `upgrade_requests` operations. */
  public static final class UpgradeRequests {
    private final Core core;

    UpgradeRequests(Core core) {
      this.core = core;
    }

    /** List upgrade requests: GET /v1/upgrade_requests, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("upgrade_requests.list", Arrays.asList(), params, options);
    }
  }

  /** The `uploads` operations. */
  public static final class Uploads {
    private final Core core;

    Uploads(Core core) {
      this.core = core;
    }

    /** Upload files: POST /v1/uploads, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("uploads.create", Arrays.asList(), params, options);
    }

    /** Read an upload: GET /v1/uploads/{upload_id}, params in the query. */
    public Object get(String uploadId) {
      return get(uploadId, null, null);
    }

    public Object get(String uploadId, Map<String, ?> params) {
      return get(uploadId, params, null);
    }

    public Object get(String uploadId, Map<String, ?> params, RequestOptions options) {
      return core.request("uploads.get", Arrays.asList(uploadId), params, options);
    }
  }

  /** The `usage` operations. */
  public static final class Usage {
    private final Core core;

    Usage(Core core) {
      this.core = core;
    }

    /** Read usage: GET /v1/usage, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("usage.get", Arrays.asList(), params, options);
    }
  }

  /** The `verifications` operations. */
  public static final class Verifications {
    private final Core core;

    Verifications(Core core) {
      this.core = core;
    }

    /** Verify a file: POST /v1/verifications, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.create", Arrays.asList(), params, options);
    }

    /** Export verifications: GET /v1/verifications/export, params in the query. */
    public Object export() {
      return export(null, null);
    }

    public Object export(Map<String, ?> params) {
      return export(params, null);
    }

    public Object export(Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.export", Arrays.asList(), params, options);
    }

    /** Get a verification: GET /v1/verifications/{verification_id}, params in the query. */
    public Object get(String verificationId) {
      return get(verificationId, null, null);
    }

    public Object get(String verificationId, Map<String, ?> params) {
      return get(verificationId, params, null);
    }

    public Object get(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.get", Arrays.asList(verificationId), params, options);
    }

    /** List verifications: GET /v1/verifications, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.list", Arrays.asList(), params, options);
    }

    /** Get the signed result: GET /v1/verifications/{verification_id}/result, params in the query. */
    public Object result(String verificationId) {
      return result(verificationId, null, null);
    }

    public Object result(String verificationId, Map<String, ?> params) {
      return result(verificationId, params, null);
    }

    public Object result(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.result", Arrays.asList(verificationId), params, options);
    }

    /** Share a result: POST /v1/verifications/{verification_id}/share, params in the body. */
    public Object share(String verificationId) {
      return share(verificationId, null, null);
    }

    public Object share(String verificationId, Map<String, ?> params) {
      return share(verificationId, params, null);
    }

    public Object share(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.share", Arrays.asList(verificationId), params, options);
    }

    /** Stop sharing a verification's result: DELETE /v1/verifications/{verification_id}/share, params in the query. */
    public Object unshare(String verificationId) {
      return unshare(verificationId, null, null);
    }

    public Object unshare(String verificationId, Map<String, ?> params) {
      return unshare(verificationId, params, null);
    }

    public Object unshare(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.unshare", Arrays.asList(verificationId), params, options);
    }

    /** Change a verification's notes: PATCH /v1/verifications/{verification_id}, params in the body. */
    public Object update(String verificationId) {
      return update(verificationId, null, null);
    }

    public Object update(String verificationId, Map<String, ?> params) {
      return update(verificationId, params, null);
    }

    public Object update(String verificationId, Map<String, ?> params, RequestOptions options) {
      return core.request("verifications.update", Arrays.asList(verificationId), params, options);
    }
  }

  /** The `verify_page_feedback` operations. */
  public static final class VerifyPageFeedback {
    private final Core core;

    VerifyPageFeedback(Core core) {
      this.core = core;
    }

    /** List reports of a wrong result: GET /v1/verify_pages/{verify_page_id}/feedback, params in the query. */
    public Object list(String verifyPageId) {
      return list(verifyPageId, null, null);
    }

    public Object list(String verifyPageId, Map<String, ?> params) {
      return list(verifyPageId, params, null);
    }

    public Object list(String verifyPageId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_page_feedback.list", Arrays.asList(verifyPageId), params, options);
    }

    /** Mark a report reviewed: POST /v1/verify_pages/{verify_page_id}/feedback/{feedback_id}/review, params in the body. */
    public Object review(String verifyPageId, String feedbackId) {
      return review(verifyPageId, feedbackId, null, null);
    }

    public Object review(String verifyPageId, String feedbackId, Map<String, ?> params) {
      return review(verifyPageId, feedbackId, params, null);
    }

    public Object review(String verifyPageId, String feedbackId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_page_feedback.review", Arrays.asList(verifyPageId, feedbackId), params, options);
    }
  }

  /** The `verify_pages` operations. */
  public static final class VerifyPages {
    private final Core core;

    VerifyPages(Core core) {
      this.core = core;
    }

    /** Check against a verify page: POST /v1/public/verify_pages/{slug}/verifications, params in the body. */
    public Object check(String slug) {
      return check(slug, null, null);
    }

    public Object check(String slug, Map<String, ?> params) {
      return check(slug, params, null);
    }

    public Object check(String slug, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.check", Arrays.asList(slug), params, options);
    }

    /** Create a system's verify page: POST /v1/verify_pages, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.create", Arrays.asList(), params, options);
    }

    /** Get a verify page: GET /v1/verify_pages/{verify_page_id}, params in the query. */
    public Object get(String verifyPageId) {
      return get(verifyPageId, null, null);
    }

    public Object get(String verifyPageId, Map<String, ?> params) {
      return get(verifyPageId, params, null);
    }

    public Object get(String verifyPageId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.get", Arrays.asList(verifyPageId), params, options);
    }

    /** List verify pages: GET /v1/verify_pages, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.list", Arrays.asList(), params, options);
    }

    /** Publish a verify page: POST /v1/verify_pages/{verify_page_id}/publish, params in the body. */
    public Object publish(String verifyPageId) {
      return publish(verifyPageId, null, null);
    }

    public Object publish(String verifyPageId, Map<String, ?> params) {
      return publish(verifyPageId, params, null);
    }

    public Object publish(String verifyPageId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.publish", Arrays.asList(verifyPageId), params, options);
    }

    /** Unpublish a verify page: POST /v1/verify_pages/{verify_page_id}/unpublish, params in the body. */
    public Object unpublish(String verifyPageId) {
      return unpublish(verifyPageId, null, null);
    }

    public Object unpublish(String verifyPageId, Map<String, ?> params) {
      return unpublish(verifyPageId, params, null);
    }

    public Object unpublish(String verifyPageId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.unpublish", Arrays.asList(verifyPageId), params, options);
    }

    /** Change a verify page: PATCH /v1/verify_pages/{verify_page_id}, params in the body. */
    public Object update(String verifyPageId) {
      return update(verifyPageId, null, null);
    }

    public Object update(String verifyPageId, Map<String, ?> params) {
      return update(verifyPageId, params, null);
    }

    public Object update(String verifyPageId, Map<String, ?> params, RequestOptions options) {
      return core.request("verify_pages.update", Arrays.asList(verifyPageId), params, options);
    }
  }

  /** The `watermark_keys` operations. */
  public static final class WatermarkKeys {
    private final Core core;

    WatermarkKeys(Core core) {
      this.core = core;
    }

    /** Get a watermark key: GET /v1/watermark_keys/{watermark_key_id}, params in the query. */
    public Object get(String watermarkKeyId) {
      return get(watermarkKeyId, null, null);
    }

    public Object get(String watermarkKeyId, Map<String, ?> params) {
      return get(watermarkKeyId, params, null);
    }

    public Object get(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.get", Arrays.asList(watermarkKeyId), params, options);
    }

    /** Import a key for attribution: POST /v1/watermark_keys/import, params in the body. */
    public Object import_() {
      return import_(null, null);
    }

    public Object import_(Map<String, ?> params) {
      return import_(params, null);
    }

    public Object import_(Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.import", Arrays.asList(), params, options);
    }

    /** Move a registered key to attribution: POST /v1/watermark_keys/{watermark_key_id}/import, params in the body. */
    public Object importRegistered(String watermarkKeyId) {
      return importRegistered(watermarkKeyId, null, null);
    }

    public Object importRegistered(String watermarkKeyId, Map<String, ?> params) {
      return importRegistered(watermarkKeyId, params, null);
    }

    public Object importRegistered(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.import_registered", Arrays.asList(watermarkKeyId), params, options);
    }

    /** List a system's watermark keys: GET /v1/systems/{system}/watermark_keys, params in the query. */
    public Object list(String system) {
      return list(system, null, null);
    }

    public Object list(String system, Map<String, ?> params) {
      return list(system, params, null);
    }

    public Object list(String system, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.list", Arrays.asList(system), params, options);
    }

    /** List registered and imported keys: GET /v1/watermark_keys, params in the query. */
    public Object listImported() {
      return listImported(null, null);
    }

    public Object listImported(Map<String, ?> params) {
      return listImported(params, null);
    }

    public Object listImported(Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.list_imported", Arrays.asList(), params, options);
    }

    /** Register a key for detection: POST /v1/watermark_keys/register, params in the body. */
    public Object register() {
      return register(null, null);
    }

    public Object register(Map<String, ?> params) {
      return register(params, null);
    }

    public Object register(Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.register", Arrays.asList(), params, options);
    }

    /** Reply to staff: POST /v1/watermark_keys/{watermark_key_id}/messages, params in the body. */
    public Object reply(String watermarkKeyId) {
      return reply(watermarkKeyId, null, null);
    }

    public Object reply(String watermarkKeyId, Map<String, ?> params) {
      return reply(watermarkKeyId, params, null);
    }

    public Object reply(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.reply", Arrays.asList(watermarkKeyId), params, options);
    }

    /** Rotate a watermark key: POST /v1/watermark_keys/{watermark_key_id}/rotate, params in the body. */
    public Object rotate(String watermarkKeyId) {
      return rotate(watermarkKeyId, null, null);
    }

    public Object rotate(String watermarkKeyId, Map<String, ?> params) {
      return rotate(watermarkKeyId, params, null);
    }

    public Object rotate(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.rotate", Arrays.asList(watermarkKeyId), params, options);
    }

    /** Send the wrapped key: POST /v1/watermark_keys/{watermark_key_id}/material, params in the body. */
    public Object sendMaterial(String watermarkKeyId) {
      return sendMaterial(watermarkKeyId, null, null);
    }

    public Object sendMaterial(String watermarkKeyId, Map<String, ?> params) {
      return sendMaterial(watermarkKeyId, params, null);
    }

    public Object sendMaterial(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.send_material", Arrays.asList(watermarkKeyId), params, options);
    }

    /** Withdraw a key: POST /v1/watermark_keys/{watermark_key_id}/withdraw, params in the body. */
    public Object withdraw(String watermarkKeyId) {
      return withdraw(watermarkKeyId, null, null);
    }

    public Object withdraw(String watermarkKeyId, Map<String, ?> params) {
      return withdraw(watermarkKeyId, params, null);
    }

    public Object withdraw(String watermarkKeyId, Map<String, ?> params, RequestOptions options) {
      return core.request("watermark_keys.withdraw", Arrays.asList(watermarkKeyId), params, options);
    }
  }

  /** The `webhook_deliveries` operations. */
  public static final class WebhookDeliveries {
    private final Core core;

    WebhookDeliveries(Core core) {
      this.core = core;
    }

    /** Get a webhook delivery: GET /v1/webhook_deliveries/{delivery_id}, params in the query. */
    public Object get(String deliveryId) {
      return get(deliveryId, null, null);
    }

    public Object get(String deliveryId, Map<String, ?> params) {
      return get(deliveryId, params, null);
    }

    public Object get(String deliveryId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhook_deliveries.get", Arrays.asList(deliveryId), params, options);
    }

    /** List webhook deliveries: GET /v1/webhook_deliveries, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("webhook_deliveries.list", Arrays.asList(), params, options);
    }

    /** Resend a delivery: POST /v1/webhook_deliveries/{delivery_id}/resend, params in the body. */
    public Object resend(String deliveryId) {
      return resend(deliveryId, null, null);
    }

    public Object resend(String deliveryId, Map<String, ?> params) {
      return resend(deliveryId, params, null);
    }

    public Object resend(String deliveryId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhook_deliveries.resend", Arrays.asList(deliveryId), params, options);
    }
  }

  /** The `webhook_inbox` operations. */
  public static final class WebhookInbox {
    private final Core core;

    WebhookInbox(Core core) {
      this.core = core;
    }

    /** Clear the webhook inbox: DELETE /v1/webhook_inbox/requests, params in the query. */
    public Object clear() {
      return clear(null, null);
    }

    public Object clear(Map<String, ?> params) {
      return clear(params, null);
    }

    public Object clear(Map<String, ?> params, RequestOptions options) {
      return core.request("webhook_inbox.clear", Arrays.asList(), params, options);
    }

    /** Read the webhook inbox: GET /v1/webhook_inbox, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("webhook_inbox.get", Arrays.asList(), params, options);
    }
  }

  /** The `webhooks` operations. */
  public static final class Webhooks {
    private final Core core;

    Webhooks(Core core) {
      this.core = core;
    }

    /** Create a webhook endpoint: POST /v1/webhook_endpoints, params in the body. */
    public Object create() {
      return create(null, null);
    }

    public Object create(Map<String, ?> params) {
      return create(params, null);
    }

    public Object create(Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.create", Arrays.asList(), params, options);
    }

    /** Delete a webhook endpoint: DELETE /v1/webhook_endpoints/{endpoint_id}, params in the query. */
    public Object delete(String endpointId) {
      return delete(endpointId, null, null);
    }

    public Object delete(String endpointId, Map<String, ?> params) {
      return delete(endpointId, params, null);
    }

    public Object delete(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.delete", Arrays.asList(endpointId), params, options);
    }

    /** Get a webhook endpoint: GET /v1/webhook_endpoints/{endpoint_id}, params in the query. */
    public Object get(String endpointId) {
      return get(endpointId, null, null);
    }

    public Object get(String endpointId, Map<String, ?> params) {
      return get(endpointId, params, null);
    }

    public Object get(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.get", Arrays.asList(endpointId), params, options);
    }

    /** Read webhook health: GET /v1/webhook_endpoints/health, params in the query. */
    public Object health() {
      return health(null, null);
    }

    public Object health(Map<String, ?> params) {
      return health(params, null);
    }

    public Object health(Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.health", Arrays.asList(), params, options);
    }

    /** List webhook endpoints: GET /v1/webhook_endpoints, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.list", Arrays.asList(), params, options);
    }

    /** Read the webhook public key: GET /v1/webhooks/public_key, params in the query. */
    public Object publicKey() {
      return publicKey(null, null);
    }

    public Object publicKey(Map<String, ?> params) {
      return publicKey(params, null);
    }

    public Object publicKey(Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.public_key", Arrays.asList(), params, options);
    }

    /** Resend missed deliveries: POST /v1/webhook_endpoints/{endpoint_id}/recover, params in the body. */
    public Object recover(String endpointId) {
      return recover(endpointId, null, null);
    }

    public Object recover(String endpointId, Map<String, ?> params) {
      return recover(endpointId, params, null);
    }

    public Object recover(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.recover", Arrays.asList(endpointId), params, options);
    }

    /** Roll a webhook secret: POST /v1/webhook_endpoints/{endpoint_id}/roll_secret, params in the body. */
    public Object rollSecret(String endpointId) {
      return rollSecret(endpointId, null, null);
    }

    public Object rollSecret(String endpointId, Map<String, ?> params) {
      return rollSecret(endpointId, params, null);
    }

    public Object rollSecret(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.roll_secret", Arrays.asList(endpointId), params, options);
    }

    /** Send a test event: POST /v1/webhook_endpoints/{endpoint_id}/test, params in the body. */
    public Object test(String endpointId) {
      return test(endpointId, null, null);
    }

    public Object test(String endpointId, Map<String, ?> params) {
      return test(endpointId, params, null);
    }

    public Object test(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.test", Arrays.asList(endpointId), params, options);
    }

    /** Change a webhook endpoint: PATCH /v1/webhook_endpoints/{endpoint_id}, params in the body. */
    public Object update(String endpointId) {
      return update(endpointId, null, null);
    }

    public Object update(String endpointId, Map<String, ?> params) {
      return update(endpointId, params, null);
    }

    public Object update(String endpointId, Map<String, ?> params, RequestOptions options) {
      return core.request("webhooks.update", Arrays.asList(endpointId), params, options);
    }
  }

  /** The `workspace` operations. */
  public static final class Workspace {
    private final Core core;

    Workspace(Core core) {
      this.core = core;
    }

    /** Read the workspace: GET /v1/workspace, params in the query. */
    public Object get() {
      return get(null, null);
    }

    public Object get(Map<String, ?> params) {
      return get(params, null);
    }

    public Object get(Map<String, ?> params, RequestOptions options) {
      return core.request("workspace.get", Arrays.asList(), params, options);
    }
  }

  /** The `workspace_members` operations. */
  public static final class WorkspaceMembers {
    private final Core core;

    WorkspaceMembers(Core core) {
      this.core = core;
    }

    /** List the members: GET /v1/members, params in the query. */
    public Object list() {
      return list(null, null);
    }

    public Object list(Map<String, ?> params) {
      return list(params, null);
    }

    public Object list(Map<String, ?> params, RequestOptions options) {
      return core.request("workspace_members.list", Arrays.asList(), params, options);
    }
  }

}
