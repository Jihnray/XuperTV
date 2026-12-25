package c9;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$mipmap;
import core.request.result.DeviceData;
import eb.d0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends c<DeviceData> {
    private ee.l<? super Boolean, td.t> e;

    public static final class a extends f9.a {
        final /* synthetic */ DeviceData b;
        final /* synthetic */ ImageView c;
        final /* synthetic */ f d;

        a(DeviceData deviceData, ImageView imageView, f fVar) {
            this.b = deviceData;
            this.c = imageView;
            this.d = fVar;
        }

        @Override // f9.a
        public void c(View view) {
            DeviceData deviceData = this.b;
            deviceData.setSelected(!deviceData.isSelected());
            this.c.setImageResource(this.b.isSelected() ? R$mipmap.icon_device_selected : R$mipmap.icon_device_unselected);
            List<DeviceData> listG = this.d.g();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (((DeviceData) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            ee.l<Boolean, td.t> lVarS = this.d.s();
            if (lVarS != null) {
                lVarS.invoke(Boolean.valueOf(size > 0));
            }
        }
    }

    @Override // c9.c
    public long getItemId(int i) {
        return i;
    }

    public f() {
        super(R$layout.item_device_limit, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ((RecyclerView.f0) gVar).itemView.setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 */
    @Override // c9.c
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final g gVar, DeviceData deviceData) {
        int i;
        String strF;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(deviceData, "bean");
        int i2 = R$id.tvDevice;
        String deviceName = deviceData.getDeviceName();
        String str = "unknown";
        if (deviceName == null) {
            deviceName = "unknown";
        }
        gVar.c(i2, deviceName);
        int i3 = R$id.tvLocation;
        String loginCountry = deviceData.getLoginCountry();
        if (loginCountry == null) {
            loginCountry = "unknown";
        }
        gVar.c(i3, loginCountry);
        int i4 = R$id.tvTime;
        String loginTime = deviceData.getLoginTime();
        if (loginTime != null && (strF = d0.a.f(loginTime, "HH:mm dd/MM/yyyy")) != null) {
            str = strF;
        }
        gVar.c(i4, str);
        ImageView imageView = (ImageView) gVar.a(R$id.ivDevice);
        String loginType = deviceData.getLoginType();
        if (loginType != null) {
            switch (loginType) {
                case "1":
                case "2":
                    i = R$mipmap.icon_tv;
                    break;
                case "3":
                    i = R$mipmap.icon_mob;
                    break;
                case "4":
                    i = R$mipmap.icon_web;
                    break;
                default:
                    i = R$mipmap.icon_unknow;
                    break;
            }
        } else {
            i = R$mipmap.icon_unknow;
        }
        imageView.setImageResource(i);
        ImageView imageView2 = (ImageView) gVar.a(R$id.ivChoose);
        imageView2.setImageResource(deviceData.isSelected() ? R$mipmap.icon_device_selected : R$mipmap.icon_device_unselected);
        List<DeviceData> listG = g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((DeviceData) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        ee.l<? super Boolean, td.t> lVar = this.e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(size > 0));
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c9.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                f.r(gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new a(deviceData, imageView2, this));
    }

    public final ee.l<Boolean, td.t> s() {
        return this.e;
    }

    public final void t(ee.l<? super Boolean, td.t> lVar) {
        this.e = lVar;
    }
}
