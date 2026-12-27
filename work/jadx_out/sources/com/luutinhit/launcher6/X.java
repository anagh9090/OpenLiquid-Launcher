package com.luutinhit.launcher6;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class X implements InterfaceC1590k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17510a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17511b;

    public X(Z z5, int i6) {
        this.f17510a = i6;
        switch (i6) {
            case 1:
                this.f17511b = new V(z5);
                return;
            default:
                this.f17511b = z5;
                return;
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1590k
    public final long a(XmlResourceParser xmlResourceParser) {
        switch (this.f17510a) {
            case 0:
                Z z5 = (Z) this.f17511b;
                P2 c6 = P2.c(z5.f18426b);
                if (c6 != null) {
                    String str = (String) c6.f17276l;
                    Resources resources = (Resources) c6.f17277m;
                    int identifier = resources.getIdentifier("partner_folder", "xml", str);
                    if (identifier != 0) {
                        XmlResourceParser xml = resources.getXml(identifier);
                        C1594l.b(xml, "folder");
                        HashMap hashMap = new HashMap();
                        hashMap.put("favorite", new V(z5));
                        hashMap.put("shortcut", new C1582i(z5, resources, 1));
                        return new C1582i(z5, hashMap, 0).a(xml);
                    }
                }
                return -1L;
            default:
                int depth = xmlResourceParser.getDepth();
                long j6 = -1;
                while (true) {
                    int next = xmlResourceParser.next();
                    if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                        return j6;
                    }
                    if (next == 2 && j6 <= -1 && "favorite".equals(xmlResourceParser.getName())) {
                        j6 = ((V) this.f17511b).a(xmlResourceParser);
                    }
                }
                break;
        }
    }
}
