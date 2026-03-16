export interface AppMessage {
    code: string;
    messageType: "ERROR" | "WARN" | "INFO" | "SUCCESS";
}

export interface AppResponse<T> {
    result: boolean;
    messages: AppMessage[];
    outputInfo: T;
}