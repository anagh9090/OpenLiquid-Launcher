package com.luutinhit.launcher6;

import android.content.res.XmlResourceParser;

/* loaded from: classes.dex */
public final class W extends C1582i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z f17417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Z z5) {
        super(z5, z5.f(), 0);
        this.f17417d = z5;
    }

    @Override // com.luutinhit.launcher6.C1582i, com.luutinhit.launcher6.InterfaceC1590k
    public final long a(XmlResourceParser xmlResourceParser) {
        int d6 = C1594l.d(xmlResourceParser, "folderItems");
        if (d6 != 0) {
            xmlResourceParser = this.f17417d.f18427c.getXml(d6);
            C1594l.b(xmlResourceParser, "folder");
        }
        return super.a(xmlResourceParser);
    }
}
