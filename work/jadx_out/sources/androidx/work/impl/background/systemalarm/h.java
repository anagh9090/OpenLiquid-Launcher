package androidx.work.impl.background.systemalarm;

import J0.n;
import Q0.i;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class h implements K0.c {

    /* renamed from: k, reason: collision with root package name */
    public final Context f6642k;

    static {
        n.e("SystemAlarmScheduler");
    }

    public h(Context context) {
        this.f6642k = context.getApplicationContext();
    }

    @Override // K0.c
    public final void b(String str) {
        int i6 = b.f6608n;
        Context context = this.f6642k;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        context.startService(intent);
    }

    @Override // K0.c
    public final void c(i... iVarArr) {
        for (i iVar : iVarArr) {
            n c6 = n.c();
            String str = iVar.f2676a;
            c6.a(new Throwable[0]);
            String str2 = iVar.f2676a;
            Context context = this.f6642k;
            context.startService(b.c(context, str2));
        }
    }

    @Override // K0.c
    public final boolean f() {
        return true;
    }
}
