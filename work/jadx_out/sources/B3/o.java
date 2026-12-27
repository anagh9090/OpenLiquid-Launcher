package B3;

import D3.A;
import O.C0072e;
import O.InterfaceC0071d;
import O.S;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.luutinhit.launcher6.InterfaceC1587j0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.AppsLibraryItemFull;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import j4.InterfaceC1844b;
import java.util.ArrayList;
import o3.InterfaceC1989e;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements A, com.luutinhit.launcher6.appslibrary.x, InterfaceC1844b, InterfaceC1587j0, InterfaceC1989e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f581k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f582l;

    public /* synthetic */ o(KeyEvent.Callback callback, int i6) {
        this.f581k = i6;
        this.f582l = callback;
    }

    @Override // com.luutinhit.launcher6.appslibrary.x
    public void a() {
        AppsLibraryItemFull appsLibraryItemFull = (AppsLibraryItemFull) this.f582l;
        Launcher launcher = appsLibraryItemFull.f17629W0;
        if (launcher != null) {
            if (appsLibraryItemFull.f17633a1 == null) {
                appsLibraryItemFull.f17633a1 = new com.luutinhit.launcher6.appslibrary.h(launcher);
            }
            ArrayList arrayList = appsLibraryItemFull.f17632Z0;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            appsLibraryItemFull.f17633a1.d(appsLibraryItemFull.f17628V0, arrayList);
            if (appsLibraryItemFull.f17633a1.getParent() == null) {
                appsLibraryItemFull.f17633a1.b();
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1587j0
    public void b() {
        switch (this.f581k) {
            case 5:
                n3.j jVar = (n3.j) this.f582l;
                if (jVar.f23161P0 && jVar.B()) {
                    jVar.invalidate();
                    return;
                }
                return;
            default:
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f582l;
                if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.B()) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidate();
                    return;
                }
                return;
        }
    }

    public boolean c(f5.h hVar, int i6, Bundle bundle) {
        InterfaceC0071d interfaceC0071d;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 25 && (i6 & 1) != 0) {
            try {
                ((Q.g) hVar.f21401l).c();
                Parcelable parcelable = (Parcelable) ((Q.g) hVar.f21401l).a();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipDescription description = ((Q.g) hVar.f21401l).getDescription();
        Q.g gVar = (Q.g) hVar.f21401l;
        ClipData clipData = new ClipData(description, new ClipData.Item(gVar.b()));
        if (i7 >= 31) {
            interfaceC0071d = new R0.f(clipData, 2);
        } else {
            C0072e c0072e = new C0072e();
            c0072e.f2244l = clipData;
            c0072e.f2245m = 2;
            interfaceC0071d = c0072e;
        }
        interfaceC0071d.o(gVar.d());
        interfaceC0071d.n(bundle);
        if (S.l((AppCompatEditText) this.f582l, interfaceC0071d.b()) == null) {
            return true;
        }
        return false;
    }

    @Override // j4.InterfaceC1844b
    public void f(Object obj) {
        ((PhotoWidget) this.f582l).f18767e1 = null;
    }
}
