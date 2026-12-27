package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0183g {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f5454b;

    /* renamed from: a, reason: collision with root package name */
    public HashMap f5455a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        f5454b = hashMap;
        try {
            hashMap.put("KeyAttribute", C0180d.class.getConstructor(null));
            hashMap.put("KeyPosition", i.class.getConstructor(null));
            hashMap.put("KeyCycle", C0182f.class.getConstructor(null));
            hashMap.put("KeyTimeCycle", k.class.getConstructor(null));
            hashMap.put("KeyTrigger", m.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public C0183g(Context context, XmlResourceParser xmlResourceParser) {
        HashMap hashMap;
        HashMap hashMap2;
        char c6;
        AbstractC0178b c0180d;
        try {
            int eventType = xmlResourceParser.getEventType();
            AbstractC0178b abstractC0178b = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    if (f5454b.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (name.equals("KeyTimeCycle")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                            case -298435811:
                                if (name.equals("KeyAttribute")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                            case 540053991:
                                if (name.equals("KeyCycle")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case 1153397896:
                                if (name.equals("KeyPosition")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case 1308496505:
                                if (name.equals("KeyTrigger")) {
                                    c6 = 4;
                                    break;
                                }
                                break;
                        }
                        c6 = 65535;
                        if (c6 != 0) {
                            if (c6 != 1) {
                                if (c6 != 2) {
                                    if (c6 != 3) {
                                        if (c6 == 4) {
                                            c0180d = new m();
                                        } else {
                                            throw new NullPointerException("Key " + name + " not found");
                                        }
                                    } else {
                                        c0180d = new k();
                                    }
                                } else {
                                    c0180d = new C0182f();
                                }
                            } else {
                                c0180d = new i();
                            }
                        } else {
                            c0180d = new C0180d();
                        }
                        c0180d.e(context, Xml.asAttributeSet(xmlResourceParser));
                        b(c0180d);
                        abstractC0178b = c0180d;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC0178b != null && (hashMap2 = abstractC0178b.f5421d) != null) {
                            androidx.constraintlayout.widget.a.d(context, xmlResourceParser, hashMap2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC0178b != null && (hashMap = abstractC0178b.f5421d) != null) {
                        androidx.constraintlayout.widget.a.d(context, xmlResourceParser, hashMap);
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public final void a(p pVar) {
        boolean z5;
        Integer valueOf = Integer.valueOf(pVar.f5527c);
        HashMap hashMap = this.f5455a;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            pVar.f5545w.addAll(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) hashMap.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                AbstractC0178b abstractC0178b = (AbstractC0178b) obj;
                String str = ((androidx.constraintlayout.widget.d) pVar.f5526b.getLayoutParams()).f5641Y;
                String str2 = abstractC0178b.f5420c;
                if (str2 != null && str != null) {
                    z5 = str.matches(str2);
                } else {
                    z5 = false;
                }
                if (z5) {
                    pVar.f5545w.add(abstractC0178b);
                }
            }
        }
    }

    public final void b(AbstractC0178b abstractC0178b) {
        Integer valueOf = Integer.valueOf(abstractC0178b.f5419b);
        HashMap hashMap = this.f5455a;
        if (!hashMap.containsKey(valueOf)) {
            hashMap.put(Integer.valueOf(abstractC0178b.f5419b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(abstractC0178b.f5419b));
        if (arrayList != null) {
            arrayList.add(abstractC0178b);
        }
    }
}
