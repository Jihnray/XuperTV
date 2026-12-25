package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$drawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f893b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l f894c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d2 f895a;

    class a implements d2.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f896a = {R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f897b = {R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f898c = {R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f899d = {R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};
        private final int[] e = {R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f900f = {R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};

        private boolean f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i) {
            int iC = n2.c(context, R$attr.colorControlHighlight);
            return new ColorStateList(new int[][]{n2.f921b, n2.e, n2.f922c, n2.i}, new int[]{n2.b(context, R$attr.colorButtonNormal), p.a.c(iC, i), p.a.c(iC, i), i});
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i = R$attr.colorSwitchThumbNormal;
            ColorStateList colorStateListE = n2.e(context, i);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = n2.f921b;
                iArr2[0] = n2.b(context, i);
                iArr[1] = n2.f924f;
                iArr2[1] = n2.c(context, R$attr.colorControlActivated);
                iArr[2] = n2.i;
                iArr2[2] = n2.c(context, i);
            } else {
                int[] iArr3 = n2.f921b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = n2.f924f;
                iArr2[1] = n2.c(context, R$attr.colorControlActivated);
                iArr[2] = n2.i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private ColorStateList i(Context context) {
            return h(context, n2.c(context, R$attr.colorAccent));
        }

        private ColorStateList j(Context context) {
            return h(context, n2.c(context, R$attr.colorButtonNormal));
        }

        @Override // androidx.appcompat.widget.d2.f
        public PorterDuff.Mode b(int i) {
            if (i == R$drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.d2.f
        public Drawable c(d2 d2Var, Context context, int i) {
            if (i == R$drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{d2Var.j(context, R$drawable.abc_cab_background_internal_bg), d2Var.j(context, R$drawable.abc_cab_background_top_mtrl_alpha)});
            }
            if (i == R$drawable.abc_ratingbar_material) {
                return l(d2Var, context, R$dimen.abc_star_big);
            }
            if (i == R$drawable.abc_ratingbar_indicator_material) {
                return l(d2Var, context, R$dimen.abc_star_medium);
            }
            if (i == R$drawable.abc_ratingbar_small_material) {
                return l(d2Var, context, R$dimen.abc_star_small);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.d2.f
        public ColorStateList d(Context context, int i) {
            if (i == R$drawable.abc_edit_text_material) {
                return e.b.c(context, R$color.abc_tint_edittext);
            }
            if (i == R$drawable.abc_switch_track_mtrl_alpha) {
                return e.b.c(context, R$color.abc_tint_switch_track);
            }
            if (i == R$drawable.abc_switch_thumb_material) {
                return k(context);
            }
            if (i == R$drawable.abc_btn_default_mtrl_shape) {
                return j(context);
            }
            if (i == R$drawable.abc_btn_borderless_material) {
                return g(context);
            }
            if (i == R$drawable.abc_btn_colored_material) {
                return i(context);
            }
            if (i == R$drawable.abc_spinner_mtrl_am_alpha || i == R$drawable.abc_spinner_textfield_background_material) {
                return e.b.c(context, R$color.abc_tint_spinner);
            }
            if (f(this.f897b, i)) {
                return n2.e(context, R$attr.colorControlNormal);
            }
            if (f(this.e, i)) {
                return e.b.c(context, R$color.abc_tint_default);
            }
            if (f(this.f900f, i)) {
                return e.b.c(context, R$color.abc_tint_btn_checkable);
            }
            if (i == R$drawable.abc_seekbar_thumb_material) {
                return e.b.c(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.d2.f
        public boolean e(Context context, int i, Drawable drawable) {
            if (i == R$drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i2 = R$attr.colorControlNormal;
                m(drawableFindDrawableByLayerId, n2.c(context, i2), l.f893b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), n2.c(context, i2), l.f893b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), n2.c(context, R$attr.colorControlActivated), l.f893b);
                return true;
            }
            if (i != R$drawable.abc_ratingbar_material && i != R$drawable.abc_ratingbar_indicator_material && i != R$drawable.abc_ratingbar_small_material) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), n2.b(context, R$attr.colorControlNormal), l.f893b);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i3 = R$attr.colorControlActivated;
            m(drawableFindDrawableByLayerId2, n2.c(context, i3), l.f893b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), n2.c(context, i3), l.f893b);
            return true;
        }

        a() {
        }

        private LayerDrawable l(d2 d2Var, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableJ = d2Var.j(context, R$drawable.abc_star_black_48dp);
            Drawable drawableJ2 = d2Var.j(context, R$drawable.abc_star_half_black_48dp);
            if ((drawableJ instanceof BitmapDrawable) && drawableJ.getIntrinsicWidth() == dimensionPixelSize && drawableJ.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableJ;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableJ.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableJ2 instanceof BitmapDrawable) && drawableJ2.getIntrinsicWidth() == dimensionPixelSize && drawableJ2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableJ2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableJ2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (n1.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = l.f893b;
            }
            drawable.setColorFilter(l.e(i, mode));
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0052 */
        /* JADX WARN: Code duplicated, block: B:24:0x0058 */
        /* JADX WARN: Code duplicated, block: B:27:0x0069 */
        /* JADX WARN: Code duplicated, block: B:29:0x006d */
        @Override // androidx.appcompat.widget.d2.f
        public boolean a(Context context, int i, Drawable drawable) {
            PorterDuff.Mode mode;
            int i2;
            int iRound;
            boolean z2;
            PorterDuff.Mode mode2 = l.f893b;
            if (f(this.f896a, i)) {
                i2 = R$attr.colorControlNormal;
            } else {
                if (f(this.f898c, i)) {
                    i2 = R$attr.colorControlActivated;
                } else {
                    if (f(this.f899d, i)) {
                        mode2 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R$drawable.abc_list_divider_mtrl_alpha) {
                        mode = mode2;
                        z2 = true;
                        iRound = Math.round(40.8f);
                        i2 = R.attr.colorForeground;
                    } else if (i != R$drawable.abc_dialog_material_background) {
                        mode = mode2;
                        i2 = 0;
                        iRound = -1;
                        z2 = false;
                    }
                    mode = mode2;
                    i2 = R.attr.colorBackground;
                    iRound = -1;
                    z2 = true;
                }
                if (z2) {
                    return false;
                }
                if (n1.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(l.e(n2.c(context, i2), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                return true;
            }
            mode = mode2;
            iRound = -1;
            z2 = true;
            if (z2) {
                return false;
            }
            if (n1.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(l.e(n2.c(context, i2), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }
    }

    public synchronized Drawable c(Context context, int i) {
        return this.f895a.j(context, i);
    }

    synchronized Drawable d(Context context, int i, boolean z2) {
        return this.f895a.k(context, i, z2);
    }

    synchronized ColorStateList f(Context context, int i) {
        return this.f895a.m(context, i);
    }

    public synchronized void g(Context context) {
        this.f895a.s(context);
    }

    public static synchronized l b() {
        if (f894c == null) {
            h();
        }
        return f894c;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff.Mode mode) {
        return d2.l(i, mode);
    }

    public static synchronized void h() {
        if (f894c == null) {
            l lVar = new l();
            f894c = lVar;
            lVar.f895a = d2.h();
            f894c.f895a.u(new a());
        }
    }

    static void i(Drawable drawable, q2 q2Var, int[] iArr) {
        d2.w(drawable, q2Var, iArr);
    }
}
