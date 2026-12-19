import { WebPlugin } from '@capacitor/core';

import type { StylusPlugin } from './definitions';

export class StylusWeb extends WebPlugin implements StylusPlugin {
    async addListener() {
        return Promise.reject('StylusPlugin has no effect on web builds.');
    }
}
