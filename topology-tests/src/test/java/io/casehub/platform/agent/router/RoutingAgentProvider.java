package io.casehub.platform.agent.router;

import io.casehub.platform.agent.AgentEvent;
import io.casehub.platform.agent.AgentProvider;
import io.casehub.platform.agent.AgentSession;
import io.casehub.platform.agent.AgentSessionConfig;
import io.casehub.platform.agent.AgentSessionInit;
import io.smallrye.mutiny.Multi;

import java.nio.file.Path;

/**
 * Stub replacing the deleted platform RoutingAgentProvider.
 * Returns empty streams — integration-live tests need a real backend to pass.
 */
public final class RoutingAgentProvider implements AgentProvider {

    public static RoutingAgentProvider discover(Path projectDir) {
        return new RoutingAgentProvider();
    }

    public static RoutingAgentProvider discover(Path projectDir, String profile) {
        return new RoutingAgentProvider();
    }

    @Override
    public Multi<AgentEvent> invoke(AgentSessionConfig config) {
        return Multi.createFrom().empty();
    }

    @Override
    public AgentSession openSession(AgentSessionInit init) {
        throw new UnsupportedOperationException("RoutingAgentProvider was removed from platform — use CDI-managed AgentProvider instead");
    }
}
