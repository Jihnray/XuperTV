package z9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.os.Parcelable;
import ee.p;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends BroadcastReceiver {
    private final String a = b.class.getSimpleName();
    private p<? super Boolean, ? super UsbDevice, t> b;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        UsbDevice usbDevice;
        if (k.a(intent != null ? intent.getAction() : null, "android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("device");
            usbDevice = parcelableExtra instanceof UsbDevice ? (UsbDevice) parcelableExtra : null;
            p<? super Boolean, ? super UsbDevice, t> pVar = this.b;
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, usbDevice);
                return;
            }
            return;
        }
        if (k.a(intent != null ? intent.getAction() : null, "android.hardware.usb.action.USB_DEVICE_DETACHED")) {
            Parcelable parcelableExtra2 = intent.getParcelableExtra("device");
            usbDevice = parcelableExtra2 instanceof UsbDevice ? (UsbDevice) parcelableExtra2 : null;
            p<? super Boolean, ? super UsbDevice, t> pVar2 = this.b;
            if (pVar2 != null) {
                pVar2.invoke(Boolean.FALSE, usbDevice);
            }
        }
    }

    public final void a(p<? super Boolean, ? super UsbDevice, t> pVar) {
        this.b = pVar;
    }
}
