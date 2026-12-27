package V1;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.ads.Xs;
import h2.AbstractC1783a;
import i2.AbstractBinderC1824a;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p2.AbstractC2005b;
import q2.C2026a;
import q2.C2028c;

/* loaded from: classes.dex */
public final class y extends AbstractBinderC1824a implements U1.g, U1.h {

    /* renamed from: s, reason: collision with root package name */
    public static final Y1.b f3751s = AbstractC2005b.f23436a;

    /* renamed from: l, reason: collision with root package name */
    public final Context f3752l;

    /* renamed from: m, reason: collision with root package name */
    public final Xs f3753m;

    /* renamed from: n, reason: collision with root package name */
    public final Y1.b f3754n;

    /* renamed from: o, reason: collision with root package name */
    public final Set f3755o;

    /* renamed from: p, reason: collision with root package name */
    public final A1.p f3756p;

    /* renamed from: q, reason: collision with root package name */
    public C2026a f3757q;

    /* renamed from: r, reason: collision with root package name */
    public D1.m f3758r;

    public y(Context context, Xs xs, A1.p pVar) {
        super(3);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f3752l = context;
        this.f3753m = xs;
        this.f3756p = pVar;
        this.f3755o = (Set) pVar.f54m;
        this.f3754n = f3751s;
    }

    @Override // U1.g
    public final void O(int i6) {
        this.f3757q.k();
    }

    @Override // U1.g
    public final void Q() {
        GoogleSignInAccount googleSignInAccount;
        Parcel obtain;
        Parcel obtain2;
        boolean z5 = false;
        C2026a c2026a = this.f3757q;
        c2026a.getClass();
        try {
            try {
                c2026a.f23473A.getClass();
                Account account = new Account("<<default account>>", "com.google");
                try {
                    if ("<<default account>>".equals(account.name)) {
                        Context context = c2026a.f3843c;
                        ReentrantLock reentrantLock = S1.a.f3045c;
                        W1.w.e(context);
                        ReentrantLock reentrantLock2 = S1.a.f3045c;
                        reentrantLock2.lock();
                        try {
                            if (S1.a.f3046d == null) {
                                S1.a.f3046d = new S1.a(context.getApplicationContext());
                            }
                            S1.a aVar = S1.a.f3046d;
                            reentrantLock2.unlock();
                            String a6 = aVar.a("defaultGoogleSignInAccount");
                            if (!TextUtils.isEmpty(a6)) {
                                StringBuilder sb = new StringBuilder(20 + String.valueOf(a6).length());
                                sb.append("googleSignInAccount:");
                                sb.append(a6);
                                String a7 = aVar.a(sb.toString());
                                if (a7 != null) {
                                    try {
                                        googleSignInAccount = GoogleSignInAccount.b(a7);
                                    } catch (JSONException unused) {
                                    }
                                    Integer num = c2026a.f23475C;
                                    W1.w.e(num);
                                    W1.r rVar = new W1.r(2, account, num.intValue(), googleSignInAccount);
                                    C2028c c2028c = (C2028c) c2026a.u();
                                    obtain = Parcel.obtain();
                                    obtain.writeInterfaceToken(c2028c.f15111m);
                                    int i6 = AbstractC1783a.f21619a;
                                    obtain.writeInt(1);
                                    int b02 = android.support.v4.media.session.i.b0(obtain, 20293);
                                    android.support.v4.media.session.i.f0(obtain, 1, 4);
                                    obtain.writeInt(1);
                                    android.support.v4.media.session.i.V(obtain, 2, rVar, 0);
                                    android.support.v4.media.session.i.d0(obtain, b02);
                                    obtain.writeStrongBinder(this);
                                    obtain2 = Parcel.obtain();
                                    c2028c.f15110l.transact(12, obtain, obtain2, 0);
                                    obtain2.readException();
                                    obtain.recycle();
                                    obtain2.recycle();
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            reentrantLock2.unlock();
                            throw th;
                        }
                    }
                    c2028c.f15110l.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    obtain.recycle();
                    obtain2.recycle();
                    return;
                } catch (Throwable th2) {
                    obtain.recycle();
                    obtain2.recycle();
                    throw th2;
                }
                googleSignInAccount = null;
                Integer num2 = c2026a.f23475C;
                W1.w.e(num2);
                W1.r rVar2 = new W1.r(2, account, num2.intValue(), googleSignInAccount);
                C2028c c2028c2 = (C2028c) c2026a.u();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(c2028c2.f15111m);
                int i62 = AbstractC1783a.f21619a;
                obtain.writeInt(1);
                int b022 = android.support.v4.media.session.i.b0(obtain, 20293);
                android.support.v4.media.session.i.f0(obtain, 1, 4);
                obtain.writeInt(1);
                android.support.v4.media.session.i.V(obtain, 2, rVar2, 0);
                android.support.v4.media.session.i.d0(obtain, b022);
                obtain.writeStrongBinder(this);
                obtain2 = Parcel.obtain();
            } catch (RemoteException unused2) {
                this.f3753m.post(new A1.d(this, new q2.e(1, new T1.b(8, null), null), 22, z5));
            }
        } catch (RemoteException unused3) {
        }
    }

    @Override // U1.h
    public final void f0(T1.b bVar) {
        this.f3758r.j(bVar);
    }
}
