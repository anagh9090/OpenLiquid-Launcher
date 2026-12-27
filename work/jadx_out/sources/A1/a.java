package A1;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.C0364Sc;
import com.google.android.gms.internal.ads.C0399Yb;
import com.google.android.gms.internal.ads.InterfaceC0376Uc;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0376Uc f4c;

    /* renamed from: d, reason: collision with root package name */
    public final C0399Yb f5d = new C0399Yb(false, Collections.EMPTY_LIST);

    public a(Context context, InterfaceC0376Uc interfaceC0376Uc) {
        this.f2a = context;
        this.f4c = interfaceC0376Uc;
    }

    public final void a(String str) {
        List<String> list;
        C0399Yb c0399Yb = this.f5d;
        InterfaceC0376Uc interfaceC0376Uc = this.f4c;
        if ((interfaceC0376Uc != null && ((C0364Sc) interfaceC0376Uc).g.f10307p) || c0399Yb.f11043k) {
            if (str == null) {
                str = "";
            }
            if (interfaceC0376Uc != null) {
                ((C0364Sc) interfaceC0376Uc).a(str, null, 3);
                return;
            }
            if (c0399Yb.f11043k && (list = c0399Yb.f11044l) != null) {
                for (String str2 : list) {
                    if (!TextUtils.isEmpty(str2)) {
                        String replace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                        J j6 = r.f67A.f70c;
                        J.j(this.f2a, "", replace);
                    }
                }
            }
        }
    }

    public final boolean b() {
        InterfaceC0376Uc interfaceC0376Uc = this.f4c;
        if (((interfaceC0376Uc != null && ((C0364Sc) interfaceC0376Uc).g.f10307p) || this.f5d.f11043k) && !this.f3b) {
            return false;
        }
        return true;
    }
}
