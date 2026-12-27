package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements D.d, D.e {

    /* renamed from: A, reason: collision with root package name */
    public final f5.h f6049A;

    /* renamed from: B, reason: collision with root package name */
    public final androidx.lifecycle.t f6050B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f6051C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6052D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6053E;

    public FragmentActivity() {
        this.f6049A = new f5.h(22, new p(this));
        this.f6050B = new androidx.lifecycle.t(this);
        this.f6053E = true;
        ((com.google.android.gms.ads.internal.util.D) this.f4780o.f6886l).e("android:support:fragments", new androidx.appcompat.app.i(this, 1));
        y(new androidx.appcompat.app.j(this, 1));
    }

    public static boolean C(B b2) {
        FragmentActivity fragmentActivity;
        boolean z5 = false;
        for (o oVar : b2.f6010c.w()) {
            if (oVar != null) {
                p pVar = oVar.f6173D;
                if (pVar == null) {
                    fragmentActivity = null;
                } else {
                    fragmentActivity = pVar.f6217o;
                }
                if (fragmentActivity != null) {
                    z5 |= C(oVar.l());
                }
                J j6 = oVar.f6193X;
                EnumC0210m enumC0210m = EnumC0210m.f6285n;
                if (j6 != null) {
                    j6.c();
                    if (j6.f6082l.f6293c.compareTo(enumC0210m) >= 0) {
                        oVar.f6193X.f6082l.g();
                        z5 = true;
                    }
                }
                if (oVar.f6192W.f6293c.compareTo(enumC0210m) >= 0) {
                    oVar.f6192W.g();
                    z5 = true;
                }
            }
        }
        return z5;
    }

    public final B B() {
        return ((p) this.f6049A.f21401l).f6216n;
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f6051C);
        printWriter.print(" mResumed=");
        printWriter.print(this.f6052D);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6053E);
        if (getApplication() != null) {
            new m2.h(this, t()).N(str2, printWriter);
        }
        ((p) this.f6049A.f21401l).f6216n.q(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i6, int i7, Intent intent) {
        this.f6049A.v();
        super.onActivityResult(i6, i7, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        f5.h hVar = this.f6049A;
        hVar.v();
        super.onConfigurationChanged(configuration);
        ((p) hVar.f21401l).f6216n.h();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6050B.d(EnumC0209l.ON_CREATE);
        B b2 = ((p) this.f6049A.f21401l).f6216n;
        b2.f6030y = false;
        b2.f6031z = false;
        b2.f6006F.f6043h = false;
        b2.p(1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 == 0) {
            super.onCreatePanelMenu(i6, menu);
            getMenuInflater();
            ((p) this.f6049A.f21401l).f6216n.j();
            return true;
        }
        super.onCreatePanelMenu(i6, menu);
        return true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((p) this.f6049A.f21401l).f6216n.f6012f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((p) this.f6049A.f21401l).f6216n.k();
        this.f6050B.d(EnumC0209l.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        for (o oVar : ((p) this.f6049A.f21401l).f6216n.f6010c.w()) {
            if (oVar != null) {
                oVar.J();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        f5.h hVar = this.f6049A;
        if (i6 != 0) {
            if (i6 != 6) {
                return false;
            }
            return ((p) hVar.f21401l).f6216n.i();
        }
        return ((p) hVar.f21401l).f6216n.l();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z5) {
        for (o oVar : ((p) this.f6049A.f21401l).f6216n.f6010c.w()) {
            if (oVar != null) {
                oVar.K();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        this.f6049A.v();
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i6, Menu menu) {
        if (i6 == 0) {
            ((p) this.f6049A.f21401l).f6216n.m();
        }
        super.onPanelClosed(i6, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f6052D = false;
        ((p) this.f6049A.f21401l).f6216n.p(5);
        this.f6050B.d(EnumC0209l.ON_PAUSE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z5) {
        for (o oVar : ((p) this.f6049A.f21401l).f6216n.f6010c.w()) {
            if (oVar != null) {
                oVar.L();
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f6050B.d(EnumC0209l.ON_RESUME);
        B b2 = ((p) this.f6049A.f21401l).f6216n;
        b2.f6030y = false;
        b2.f6031z = false;
        b2.f6006F.f6043h = false;
        b2.p(7);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        if (i6 == 0) {
            super.onPreparePanel(0, view, menu);
            ((p) this.f6049A.f21401l).f6216n.o();
            return true;
        }
        super.onPreparePanel(i6, view, menu);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.f6049A.v();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        f5.h hVar = this.f6049A;
        hVar.v();
        super.onResume();
        this.f6052D = true;
        ((p) hVar.f21401l).f6216n.t(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        f5.h hVar = this.f6049A;
        hVar.v();
        super.onStart();
        this.f6053E = false;
        boolean z5 = this.f6051C;
        p pVar = (p) hVar.f21401l;
        if (!z5) {
            this.f6051C = true;
            B b2 = pVar.f6216n;
            b2.f6030y = false;
            b2.f6031z = false;
            b2.f6006F.f6043h = false;
            b2.p(4);
        }
        pVar.f6216n.t(true);
        this.f6050B.d(EnumC0209l.ON_START);
        B b6 = pVar.f6216n;
        b6.f6030y = false;
        b6.f6031z = false;
        b6.f6006F.f6043h = false;
        b6.p(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f6049A.v();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f6053E = true;
        do {
        } while (C(B()));
        B b2 = ((p) this.f6049A.f21401l).f6216n;
        b2.f6031z = true;
        b2.f6006F.f6043h = true;
        b2.p(4);
        this.f6050B.d(EnumC0209l.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((p) this.f6049A.f21401l).f6216n.f6012f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }

    public FragmentActivity(int i6) {
        super(i6);
        this.f6049A = new f5.h(22, new p(this));
        this.f6050B = new androidx.lifecycle.t(this);
        this.f6053E = true;
        ((com.google.android.gms.ads.internal.util.D) this.f4780o.f6886l).e("android:support:fragments", new androidx.appcompat.app.i(this, 1));
        y(new androidx.appcompat.app.j(this, 1));
    }
}
