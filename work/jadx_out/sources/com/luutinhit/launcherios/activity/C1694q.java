package com.luutinhit.launcherios.activity;

import android.graphics.Bitmap;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import j4.InterfaceC1844b;
import java.util.Map;

/* renamed from: com.luutinhit.launcherios.activity.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1694q implements InterfaceC1844b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20078k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ IconChangeActivity f20079l;

    public /* synthetic */ C1694q(IconChangeActivity iconChangeActivity, int i6) {
        this.f20078k = i6;
        this.f20079l = iconChangeActivity;
    }

    @Override // j4.InterfaceC1844b
    public final void f(Object obj) {
        IconChangeActivity iconChangeActivity = this.f20079l;
        switch (this.f20078k) {
            case 0:
                int i6 = IconChangeActivity.f19777W;
                iconChangeActivity.getClass();
                ((Throwable) obj).getMessage();
                return;
            case 1:
                Map map = (Map) obj;
                int i7 = IconChangeActivity.f19777W;
                if (!iconChangeActivity.isFinishing() && !iconChangeActivity.isDestroyed()) {
                    iconChangeActivity.f19787T.clear();
                    E3.e eVar = iconChangeActivity.f19781N;
                    if (eVar.f1112n != null && map != null && !map.isEmpty()) {
                        int i8 = 0;
                        int i9 = -1;
                        for (int i10 = 0; i10 < eVar.f1112n.size(); i10++) {
                            J3.a aVar = (J3.a) eVar.f1112n.get(i10);
                            Bitmap bitmap = (Bitmap) map.get(aVar.f1796d);
                            if (bitmap != null) {
                                aVar.f1794b = bitmap;
                                i8++;
                                i9 = i10;
                            }
                        }
                        if (i8 == 1) {
                            eVar.g(i9);
                        } else if (i8 > 1) {
                            eVar.f();
                        }
                    }
                    iconChangeActivity.f19779L.setVisibility(8);
                    iconChangeActivity.F();
                    SmoothButton smoothButton = iconChangeActivity.f19780M;
                    if (smoothButton != null) {
                        smoothButton.setEnabled(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i11 = IconChangeActivity.f19777W;
                ((Throwable) obj).getMessage();
                if (!iconChangeActivity.isFinishing() && !iconChangeActivity.isDestroyed()) {
                    iconChangeActivity.f19779L.setVisibility(8);
                    SmoothButton smoothButton2 = iconChangeActivity.f19780M;
                    if (smoothButton2 != null) {
                        smoothButton2.setEnabled(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                int i12 = IconChangeActivity.f19777W;
                iconChangeActivity.getClass();
                ((Throwable) obj).getMessage();
                return;
        }
    }
}
