package W1;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Xs;

/* loaded from: classes.dex */
public final class x extends Xs {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0140e f3930b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AbstractC0140e abstractC0140e, Looper looper) {
        super(looper, 2);
        this.f3930b = abstractC0140e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r0 == 5) goto L18;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f3930b.f3861w.get() != message.arg1) {
            int i6 = message.what;
            if (i6 != 2 && i6 != 1 && i6 != 7) {
                return;
            }
            t tVar = (t) message.obj;
            tVar.getClass();
            tVar.d();
            return;
        }
        int i7 = message.what;
        if (i7 != 1 && i7 != 7) {
            if (i7 == 4) {
                this.f3930b.getClass();
            }
        }
        if (!this.f3930b.f()) {
            t tVar2 = (t) message.obj;
            tVar2.getClass();
            tVar2.d();
            return;
        }
        int i8 = message.what;
        PendingIntent pendingIntent = null;
        if (i8 == 4) {
            AbstractC0140e abstractC0140e = this.f3930b;
            abstractC0140e.f3858t = new T1.b(message.arg2);
            if (!abstractC0140e.f3859u && !TextUtils.isEmpty(abstractC0140e.v()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC0140e.v());
                    AbstractC0140e abstractC0140e2 = this.f3930b;
                    if (!abstractC0140e2.f3859u) {
                        abstractC0140e2.B(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            AbstractC0140e abstractC0140e3 = this.f3930b;
            T1.b bVar = abstractC0140e3.f3858t;
            if (bVar == null) {
                bVar = new T1.b(8);
            }
            abstractC0140e3.f3848j.a(bVar);
            this.f3930b.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i8 == 5) {
            AbstractC0140e abstractC0140e4 = this.f3930b;
            T1.b bVar2 = abstractC0140e4.f3858t;
            if (bVar2 == null) {
                bVar2 = new T1.b(8);
            }
            abstractC0140e4.f3848j.a(bVar2);
            this.f3930b.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i8 == 3) {
            Object obj = message.obj;
            if (obj instanceof PendingIntent) {
                pendingIntent = (PendingIntent) obj;
            }
            this.f3930b.f3848j.a(new T1.b(message.arg2, pendingIntent));
            this.f3930b.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i8 == 6) {
            this.f3930b.B(5, null);
            InterfaceC0137b interfaceC0137b = this.f3930b.f3853o;
            if (interfaceC0137b != null) {
                interfaceC0137b.O(message.arg2);
            }
            this.f3930b.getClass();
            System.currentTimeMillis();
            AbstractC0140e.A(this.f3930b, 5, 1, null);
            return;
        }
        if (i8 == 2 && !this.f3930b.a()) {
            t tVar3 = (t) message.obj;
            tVar3.getClass();
            tVar3.d();
            return;
        }
        int i9 = message.what;
        if (i9 != 2 && i9 != 1 && i9 != 7) {
            new Exception();
            return;
        }
        t tVar4 = (t) message.obj;
        synchronized (tVar4) {
            try {
                bool = tVar4.f3921a;
                if (tVar4.f3922b) {
                    tVar4.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC0140e abstractC0140e5 = tVar4.f3925f;
            int i10 = tVar4.f3924d;
            if (i10 == 0) {
                if (!tVar4.b()) {
                    abstractC0140e5.B(1, null);
                    tVar4.a(new T1.b(8, null));
                }
            } else {
                abstractC0140e5.B(1, null);
                Bundle bundle = tVar4.e;
                if (bundle != null) {
                    pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                }
                tVar4.a(new T1.b(i10, pendingIntent));
            }
        }
        synchronized (tVar4) {
            tVar4.f3922b = true;
        }
        tVar4.d();
    }
}
