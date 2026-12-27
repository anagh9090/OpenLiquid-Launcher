package com.luutinhit.launcher6.leftpage.widgets;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j0 implements TextWatcher {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l0 f18895k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18896l;

    public j0(l0 l0Var, ArrayList arrayList) {
        this.f18895k = l0Var;
        this.f18896l = arrayList;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        String str;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = "";
        }
        this.f18895k.s(str, this.f18896l);
    }
}
