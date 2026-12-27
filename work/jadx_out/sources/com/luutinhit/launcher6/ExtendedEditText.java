package com.luutinhit.launcher6;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;

/* loaded from: classes.dex */
public class ExtendedEditText extends AppCompatEditText {

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC1643r0 f16754p;

    public ExtendedEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setTypeface(w3.m0.a(context, "fonts/TextLight.otf"));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
        if (i6 == 4 && keyEvent.getAction() == 1) {
            InterfaceC1643r0 interfaceC1643r0 = this.f16754p;
            if (interfaceC1643r0 != null) {
                ((C0) interfaceC1643r0).f16619l.P();
                return false;
            }
            return false;
        }
        return super.onKeyPreIme(i6, keyEvent);
    }

    public void setOnBackKeyListener(InterfaceC1643r0 interfaceC1643r0) {
        this.f16754p = interfaceC1643r0;
    }
}
