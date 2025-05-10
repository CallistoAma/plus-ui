export interface FileInfo {
  name: string;
  size: number;
  type: string;
  content?: string;  // 可选属性，用于保存 base64 内容
}
