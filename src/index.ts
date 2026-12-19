import { registerPlugin } from '@capacitor/core';

import type { StylusPlugin } from './definitions';

const Stylus = registerPlugin<StylusPlugin>('Stylus', {
    web: () => import('./web').then((m) => new m.StylusWeb()),
});

export * from './definitions';
export { Stylus };
