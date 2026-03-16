import Form from "react-bootstrap/Form";

interface AppInputProps {
  label: string;
  type?: string;
  placeholder?: string;
  error?: string;
  value?: string;
  onChange?: (value: string) => void;
  name?: string;
  onBlur?: () => void;
}

export default function AppInput({
  label,
  type = "text",
  placeholder,
  error,
  value,
  onChange,
  name,
  onBlur
}: AppInputProps) {
  return (
    <Form.Group className="mb-3">
      <Form.Label>{label}</Form.Label>
      <Form.Control
        name={name}
        type={type}
        value={value}
        placeholder={placeholder}
        isInvalid={Boolean(error)}
        onBlur={onBlur}
        onChange={(event) => onChange?.(event.target.value)}
      />
      {error ? <Form.Control.Feedback type="invalid">{error}</Form.Control.Feedback> : null}
    </Form.Group>
  );
}
