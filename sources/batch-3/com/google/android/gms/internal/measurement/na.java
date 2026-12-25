package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class na {
    static String a(la laVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(laVar, sb, 0);
        return sb.toString();
    }

    static final void b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(mb.a(e8.t((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof e8) {
            sb.append(": \"");
            sb.append(mb.a((e8) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof f9) {
            sb.append(" {");
            d((f9) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        b(sb, i4, "key", entry.getKey());
        b(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    private static final String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    private static void d(la laVar, StringBuilder sb, int i) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : laVar.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strConcat = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 4)));
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    b(sb, i, c(strConcat), f9.p(method2, laVar, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strConcat2 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 3)));
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    b(sb, i, c(strConcat2), f9.p(method3, laVar, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(strSubstring))) != null && (!strSubstring.endsWith("Bytes") || !map.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                String strConcat3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1)));
                Method method4 = (Method) map.get("get".concat(strSubstring));
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objP = f9.p(method4, laVar, new Object[0]);
                    if (method5 == null) {
                        if (objP instanceof Boolean) {
                            if (((Boolean) objP).booleanValue()) {
                                b(sb, i, c(strConcat3), objP);
                            }
                        } else if (objP instanceof Integer) {
                            if (((Integer) objP).intValue() != 0) {
                                b(sb, i, c(strConcat3), objP);
                            }
                        } else if (objP instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objP).floatValue()) != 0) {
                                b(sb, i, c(strConcat3), objP);
                            }
                        } else if (!(objP instanceof Double)) {
                            if (objP instanceof String) {
                                zEquals = objP.equals(BuildConfig.FLAVOR);
                            } else if (objP instanceof e8) {
                                zEquals = objP.equals(e8.b);
                            } else if (objP instanceof la) {
                                if (objP != ((la) objP).b()) {
                                    b(sb, i, c(strConcat3), objP);
                                }
                            } else if (!(objP instanceof Enum) || ((Enum) objP).ordinal() != 0) {
                                b(sb, i, c(strConcat3), objP);
                            }
                            if (!zEquals) {
                                b(sb, i, c(strConcat3), objP);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objP).doubleValue()) != 0) {
                            b(sb, i, c(strConcat3), objP);
                        }
                    } else if (((Boolean) f9.p(method5, laVar, new Object[0])).booleanValue()) {
                        b(sb, i, c(strConcat3), objP);
                    }
                }
            }
        }
        if (laVar instanceof d9) {
            throw null;
        }
        pb pbVar = ((f9) laVar).zzc;
        if (pbVar != null) {
            pbVar.g(sb, i);
        }
    }
}
