import type { PluginListenerHandle } from '@capacitor/core';

export interface StylusPointerEvent {
    x: number;
    y: number;
}

export interface StylusPlugin {
    addListener(
        eventName: 'buttonDown' | 'buttonUp',
        listenerFunc: (event: StylusPointerEvent) => void,
    ): Promise<PluginListenerHandle>;

    removeAllListeners(): Promise<void>;
}
