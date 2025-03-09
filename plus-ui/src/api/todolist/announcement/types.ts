export interface AnnouncementVO {
  /**
   * 公告标题
   */
  title: string;

  /**
   * 公告类型
   */
  type: string;

  /**
   * 创建时间
   */
  createTime: string;

}

export interface AnnouncementForm extends BaseEntity {
  /**
   * 主键
   */
  id?: string | number;

  /**
   * 公告标题
   */
  title?: string;

  /**
   * 公告类型
   */
  type?: string;

}

export interface AnnouncementQuery extends PageQuery {

    /**
     * 日期范围参数
     */
    params?: any;
}



