import "./LoginPage.css";
import {zodResolver} from "@hookform/resolvers/zod";
import {useState} from "react";
import {Controller, useForm} from "react-hook-form";
import {useTranslation} from "react-i18next";
import {FaEye, FaEyeSlash, FaFacebookSquare, FaGoogle, FaLeaf, FaLemon, FaTwitter} from "react-icons/fa";
import {useNavigate} from "react-router-dom";
import {z} from "zod";
import {useAuth} from "@/hooks/useAuth";
import {useAppStore} from "@/store/appStore";
import {toastError, toastInfo, toastSuccess} from "@/utils/toast";

const loginSchema = z.object({
    usernameOrEmail: z.string().min(1, "Email or username is required").email("Invalid email format"),
    password: z.string().min(8, "Password must be at least 6 characters")
});

type LoginFormValues = z.infer<typeof loginSchema>;

export default function LoginPage() {
    const {t} = useTranslation();
    const navigate = useNavigate();
    const {login} = useAuth();
    const setGlobalLoading = useAppStore((state) => state.setGlobalLoading);
    const [submitting, setSubmitting] = useState(false);
    const [showPassword, setShowPassword] = useState(false);

    const {
        handleSubmit,
        control,
        formState: {errors}
    } = useForm<LoginFormValues>({
        resolver: zodResolver(loginSchema),
        defaultValues: {
            usernameOrEmail: "",
            password: ""
        }
    });

    const onSubmit = async (values: LoginFormValues) => {
        setSubmitting(true);
        setGlobalLoading(true);
        try {
            await login(values);
            toastSuccess(t("loginSuccess"));
            navigate("/dashboard");
        } catch (error: any) {
            const errorCode = error.message;
            toastError(t(`${errorCode}`, {defaultValue: t("E0001")}));
        } finally {
            setSubmitting(false);
            setGlobalLoading(false);
        }
    };

    return (
        <div className="eco-login-page">
            <span className="eco-leaf eco-leaf-1"/>
            <span className="eco-leaf eco-leaf-2"/>
            <span className="eco-leaf eco-leaf-3"/>
            <span className="eco-leaf eco-leaf-4"/>

            <div className="eco-login-card">
                <div className="eco-brand-icon">
                    <FaLemon/>
                </div>

                <h1 className="eco-title">{t("storeName")}</h1>
                <p className="eco-subtitle">{t("wellnessSubtitle")}</p>

                <form className="eco-form" onSubmit={(event) => void handleSubmit(onSubmit)(event)}>
                    <div className="eco-field-wrap">
                        <Controller
                            name="usernameOrEmail"
                            control={control}
                            render={({field}) => (
                                <input
                                    {...field}
                                    type="text"
                                    className="eco-input"
                                    placeholder={t("emailAddress")}
                                    autoComplete="usernameOrEmail"
                                />
                            )}
                        />
                        <span className="eco-field-icon eco-field-dot"/>
                    </div>
                    {/*{errors.usernameOrEmail ? <div className="eco-error-text">{errors.usernameOrEmail.message}</div> : null}*/}

                    <div className="eco-field-wrap">
                        <Controller
                            name="password"
                            control={control}
                            render={({field}) => (
                                <input
                                    {...field}
                                    type={showPassword ? "text" : "password"}
                                    className="eco-input"
                                    placeholder={t("password")}
                                    autoComplete="current-password"
                                />
                            )}
                        />
                        <button
                            type="button"
                            className="eco-icon-button"
                            aria-label={showPassword ? t("hidePassword") : t("showPassword")}
                            onClick={() => setShowPassword((prev) => !prev)}
                        >
                            {showPassword ? <FaEyeSlash/> : <FaEye/>}
                        </button>
                    </div>
                    {errors.password ? <div className="eco-error-text">{errors.password.message}</div> : null}

                    <div className="eco-options-row">
                        <label className="eco-check-label">
                            <input type="checkbox" defaultChecked/>
                            <span>{t("rememberMe")}</span>
                        </label>

                        <button
                            type="button"
                            className="eco-link-button"
                            onClick={() => toastInfo(t("restoreAccessMessage"))}
                        >
                            {t("restoreAccess")}
                        </button>
                    </div>

                    <button type="submit" className="eco-submit-button" disabled={submitting}>
                        {submitting ? t("loading") : t("enterSanctuary")}
                    </button>
                </form>

                <div className="eco-divider">
                    <span/>
                    <FaLeaf/>
                    <span/>
                </div>

                <div className="eco-social-row">
                    <button
                        type="button"
                        className="eco-social-button google"
                        onClick={() => toastInfo("Google login demo")}
                    >
                        <FaGoogle/>
                        <span>Google</span>
                    </button>
                    <button
                        type="button"
                        className="eco-social-button facebook"
                        onClick={() => toastInfo("Facebook login demo")}
                    >
                        <FaFacebookSquare/>
                        <span>Facebook</span>
                    </button>
                </div>

                <div className="eco-footer-text d-flex align-items-center gap-1 justify-content-center">
                    {t("newToWellness")}
                    <button type="button" className="eco-link-inline">{t("beginJourney")}</button>
                </div>
            </div>
        </div>
    );
}
