export interface editQuery {
    current: number;
    size: number;
    tableName: string;
  }

export interface editVo {
    id: number;
    editorName: string;
    tableName: string;
    editTime: string;
    paperid: number;
}

export interface EditDataVo {
  id: number;
  changedData: JSON;
}
