package org.github.gestalt.config.reload;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Store all core reload listeners and functionality to call the on reload.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class CoreReloadListenersContainer {

    /**
     * Listeners for the core reload.
     */
    protected final List<WeakReference<CoreReloadListener>> listeners = new ArrayList<>();

    /**
     * register a core event listener.
     *
     * @param listener to register
     */
    public void registerListener(CoreReloadListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * remove a core event listener.
     *
     * @param listener to remove
     */
    public void removeListener(CoreReloadListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * cleanup the listeners and removes expired ones.
     */
    private void cleanup() {
        listeners.removeIf((it) -> it.get() == null);
    }

    /**
     * Get the current listeners.
     *
     * @return the current listeners
     */
    public List<WeakReference<CoreReloadListener>> getListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * called when the core has reloaded.
     */
    public void reload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
