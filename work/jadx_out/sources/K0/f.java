package K0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.ads.internal.util.p;
import d1.C1709c;
import d1.C1721o;
import d1.InterfaceC1713g;
import d1.s;
import d1.t;
import d1.y;
import java.io.InputStream;
import w0.InterfaceC2174a;
import w0.InterfaceC2175b;
import x0.C2228h;

/* loaded from: classes.dex */
public final class f implements InterfaceC2174a, t, InterfaceC1713g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1828k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f1829l;

    public /* synthetic */ f(Context context, int i6) {
        this.f1828k = i6;
        this.f1829l = context;
    }

    @Override // d1.InterfaceC1713g
    public Class a() {
        return InputStream.class;
    }

    public ApplicationInfo b(int i6, String str) {
        return this.f1829l.getPackageManager().getApplicationInfo(str, i6);
    }

    @Override // d1.InterfaceC1713g
    public Object c(int i6, Resources.Theme theme, Resources resources) {
        return resources.openRawResource(i6);
    }

    @Override // d1.InterfaceC1713g
    public void d(Object obj) {
        ((InputStream) obj).close();
    }

    public PackageInfo e(int i6, String str) {
        return this.f1829l.getPackageManager().getPackageInfo(str, i6);
    }

    public boolean f() {
        String nameForUid;
        boolean isInstantApp;
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f1829l;
        if (callingUid == myUid) {
            return c2.a.F(context);
        }
        if (a2.b.e() && (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) != null) {
            isInstantApp = context.getPackageManager().isInstantApp(nameForUid);
            return isInstantApp;
        }
        return false;
    }

    @Override // w0.InterfaceC2174a
    public InterfaceC2175b j(V0.b bVar) {
        Context context = this.f1829l;
        p pVar = (p) bVar.f3639n;
        I4.d.e(pVar, "callback");
        String str = (String) bVar.f3638m;
        if (str != null && str.length() != 0) {
            V0.b bVar2 = new V0.b(context, str, pVar, true);
            return new C2228h((Context) bVar2.f3637l, (String) bVar2.f3638m, (p) bVar2.f3639n, bVar2.f3636k);
        }
        throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
    }

    @Override // d1.t
    public s w(y yVar) {
        switch (this.f1828k) {
            case 3:
                return new C1709c(this.f1829l, this);
            default:
                return new C1721o(this.f1829l, 1);
        }
    }
}
