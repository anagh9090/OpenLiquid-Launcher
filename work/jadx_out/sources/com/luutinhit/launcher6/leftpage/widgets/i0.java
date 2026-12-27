package com.luutinhit.launcher6.leftpage.widgets;

import android.app.Dialog;
import android.os.Handler;
import android.text.Editable;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18884k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Dialog f18885l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18886m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D3.q f18887n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AppCompatEditText f18888o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l0 f18889p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f18890q;

    public /* synthetic */ i0(Dialog dialog, ArrayList arrayList, D3.q qVar, List list, AppCompatEditText appCompatEditText, l0 l0Var) {
        this.f18885l = dialog;
        this.f18886m = arrayList;
        this.f18887n = qVar;
        this.f18890q = list;
        this.f18888o = appCompatEditText;
        this.f18889p = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.f18884k) {
            case 0:
                List<D3.q> cachedOrBuildWorldTimezones = D3.s.getCachedOrBuildWorldTimezones();
                ((Handler) this.f18890q).post(new i0(this.f18885l, this.f18886m, this.f18887n, cachedOrBuildWorldTimezones, this.f18888o, this.f18889p));
                return;
            default:
                if (this.f18885l.isShowing()) {
                    ArrayList arrayList = this.f18886m;
                    arrayList.clear();
                    arrayList.add(this.f18887n);
                    arrayList.addAll((List) this.f18890q);
                    Editable text = this.f18888o.getText();
                    if (text != null) {
                        str = text.toString();
                    } else {
                        str = "";
                    }
                    this.f18889p.s(str, arrayList);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ i0(Handler handler, Dialog dialog, ArrayList arrayList, D3.q qVar, AppCompatEditText appCompatEditText, l0 l0Var) {
        this.f18890q = handler;
        this.f18885l = dialog;
        this.f18886m = arrayList;
        this.f18887n = qVar;
        this.f18888o = appCompatEditText;
        this.f18889p = l0Var;
    }
}
