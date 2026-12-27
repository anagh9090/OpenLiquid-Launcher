package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class Sm implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10234k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f10235l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f10236m;

    public /* synthetic */ Sm(int i6, Object obj, Object obj2) {
        this.f10234k = i6;
        this.f10235l = obj;
        this.f10236m = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f10234k) {
            case 0:
                Vm vm = (Vm) this.f10235l;
                vm.f10712o.a(vm.f10713p);
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "dismiss");
                vm.K3(vm.f10713p, "rtsdc", hashMap);
                D1.b bVar = (D1.b) this.f10236m;
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
            case 1:
                Vm vm2 = (Vm) this.f10235l;
                vm2.f10712o.a(vm2.f10713p);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "dismiss");
                vm2.K3(vm2.f10713p, "dialog_click", hashMap2);
                D1.b bVar2 = (D1.b) this.f10236m;
                if (bVar2 != null) {
                    bVar2.b();
                    return;
                }
                return;
            default:
                ((JsPromptResult) this.f10235l).confirm(((EditText) this.f10236m).getText().toString());
                return;
        }
    }
}
