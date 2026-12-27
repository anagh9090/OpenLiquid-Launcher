package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class Tm implements DialogInterface.OnCancelListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10328k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Vm f10329l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ D1.b f10330m;

    public /* synthetic */ Tm(Vm vm, D1.b bVar, int i6) {
        this.f10328k = i6;
        this.f10329l = vm;
        this.f10330m = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f10328k) {
            case 0:
                Vm vm = this.f10329l;
                vm.f10712o.a(vm.f10713p);
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "dismiss");
                vm.K3(vm.f10713p, "rtsdc", hashMap);
                D1.b bVar = this.f10330m;
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
            default:
                Vm vm2 = this.f10329l;
                vm2.f10712o.a(vm2.f10713p);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "dismiss");
                vm2.K3(vm2.f10713p, "dialog_click", hashMap2);
                D1.b bVar2 = this.f10330m;
                if (bVar2 != null) {
                    bVar2.b();
                    return;
                }
                return;
        }
    }
}
