# @opengraphica/capacitor-stylus

Receive pen/stylus related events that aren't natively forwarded to the webview.

## Install

To use npm

```bash
npm install @opengraphica/capacitor-stylus
````

To use yarn

```bash
yarn add @opengraphica/capacitor-stylus
```

Sync native files

```bash
npx cap sync
```

## API

<docgen-index>

* [`addListener('buttonDown' | 'buttonUp', ...)`](#addlistenerbuttondown--buttonup-)
* [`removeAllListeners()`](#removealllisteners)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### addListener('buttonDown' | 'buttonUp', ...)

```typescript
addListener(eventName: 'buttonDown' | 'buttonUp', listenerFunc: (event: StylusPointerEvent) => void) => Promise<PluginListenerHandle>
```

| Param              | Type                                                                                  |
| ------------------ | ------------------------------------------------------------------------------------- |
| **`eventName`**    | <code>'buttonDown' \| 'buttonUp'</code>                                               |
| **`listenerFunc`** | <code>(event: <a href="#styluspointerevent">StylusPointerEvent</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### StylusPointerEvent

| Prop    | Type                |
| ------- | ------------------- |
| **`x`** | <code>number</code> |
| **`y`** | <code>number</code> |

</docgen-api>
